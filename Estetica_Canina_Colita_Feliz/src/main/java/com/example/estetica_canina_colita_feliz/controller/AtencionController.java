package com.example.estetica_canina_colita_feliz.controller;

import com.example.estetica_canina_colita_feliz.dao.AtencionMascotaDaoMySql;
import com.example.estetica_canina_colita_feliz.dao.TutorDaoMySql;
import com.example.estetica_canina_colita_feliz.model.AtencionMascota;
import com.example.estetica_canina_colita_feliz.model.BanoSanitario;
import com.example.estetica_canina_colita_feliz.model.CorteYEstilismo;
import com.example.estetica_canina_colita_feliz.model.Tutor;
import com.example.estetica_canina_colita_feliz.repository.AtencionMascotaRepository;
import com.example.estetica_canina_colita_feliz.repository.TutorRepository;
import javafx.beans.property.SimpleObjectProperty;
import javafx.beans.property.SimpleStringProperty;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.stage.Modality;
import javafx.stage.Stage;

import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

public class AtencionController {

    private final AtencionMascotaRepository repoAtencion = new AtencionMascotaRepository(new AtencionMascotaDaoMySql());
    private final TutorRepository repoTutor = new TutorRepository(new TutorDaoMySql());
    private final List<String> ESTADOS = List.of("En espera", "En proceso", "Listo", "Entregado");

    @FXML private TextField txtFicha;
    @FXML private TextField txtNombreMascota;
    @FXML private TextField txtFechaAtencion;
    @FXML private TextField txtPeso;
    @FXML private TextField txtRut;
    @FXML private TextField txtBuscarMascota;
    @FXML private TextField txtPrecioBase;
    @FXML private ChoiceBox<String> comboPelaje;
    @FXML private RadioButton rButtonBanoSanitario;
    @FXML private RadioButton rButtonCorteYEstilismo;
    @FXML private ChoiceBox<String> comboTipoShampu;
    @FXML private CheckBox checkBoxLimpiezaOidos;
    @FXML private ChoiceBox<String> comboTipoCorte;
    @FXML private ComboBox<String> comboEstado;
    @FXML private CheckBox checkBoxCorteUñas;

    @FXML private Button btnLimpiarOnAction;
    @FXML private Button btnGuardarOnAction;
    @FXML private Button btnIrATutoresOnAction;
    @FXML private Button btnEliminarOnAction;
    @FXML private Button btnEditarOnAction;

    @FXML private Label lblMensaje;

    @FXML private TableView<AtencionMascota> tablaAtencion;
    @FXML private TableColumn<AtencionMascota, String> colFicha;
    @FXML private TableColumn<AtencionMascota, String> colTutor;
    @FXML private TableColumn<AtencionMascota, String> colNombreMascota;
    @FXML private TableColumn<AtencionMascota, String> colFechaAtencion;
    @FXML private TableColumn<AtencionMascota, String> colServicio;
    @FXML private TableColumn<AtencionMascota, String> colEstado;
    @FXML private TableColumn<AtencionMascota, Integer> colPrecioTotal;

    private final ToggleGroup grupoServicio = new ToggleGroup();
    private final ObservableList<AtencionMascota> listaObservable = FXCollections.observableArrayList();
    private List<AtencionMascota> lista = new ArrayList<>();
    private AtencionMascota atencionSeleccionada = null;

    private final AtencionMascotaRepository atencionRepo = new AtencionMascotaRepository(new AtencionMascotaDaoMySql());
    private final TutorRepository tutorRepo = new TutorRepository(new TutorDaoMySql());

    @FXML
    public void initialize() {
        configurarFormulario();
        configurarTabla();
        configurarEventos();
        cargarTablaDesdeBD();
    }

    // Utilización del label para mensajes (igual que en TutorController)
    private void mostrarEstado(String mensaje, String colorHex) {
        lblMensaje.setText(mensaje);
        lblMensaje.setStyle("-fx-text-fill: " + colorHex + "; -fx-font-weight: bold;");
    }

    private void configurarFormulario() {
        rButtonBanoSanitario.setToggleGroup(grupoServicio);
        rButtonCorteYEstilismo.setToggleGroup(grupoServicio);
        rButtonBanoSanitario.setSelected(true);
        actualizarCamposPorTipo();

        comboPelaje.getItems().addAll("Corto", "Medio", "Largo");
        comboTipoShampu.getItems().addAll("Hipoalergenico", "Antipulgas");
        comboTipoCorte.getItems().addAll("Verano", "Raza");

        comboEstado.getItems().addAll(ESTADOS);
        comboEstado.setValue("En espera");
        comboEstado.setDisable(true);
        lblMensaje.setText("");
    }

    private void configurarTabla() {
        colFicha.setCellValueFactory(dato -> new SimpleStringProperty(dato.getValue().getCodigo()));
        colNombreMascota.setCellValueFactory(dato -> new SimpleStringProperty(dato.getValue().getNombreDeMascota()));
        colFechaAtencion.setCellValueFactory(dato -> new SimpleStringProperty(dato.getValue().getFechaDeAtencion()));
        colEstado.setCellValueFactory(dato -> new SimpleStringProperty(dato.getValue().getEstado()));

        colTutor.setCellValueFactory(dato -> {
            Tutor t = dato.getValue().getTutor();
            return new SimpleStringProperty(t.getRut());
        });

        colServicio.setCellValueFactory(dato -> {
            if (dato.getValue() instanceof BanoSanitario) {
                return new SimpleStringProperty("Baño Sanitario");
            } else {
                return new SimpleStringProperty("Corte y Estilismo");
            }
        });

        colPrecioTotal.setCellValueFactory(dato -> {
            AtencionMascota a = dato.getValue();
            int total = a.CalculoDeAtencion(a.getPesoKg());
            return new SimpleObjectProperty<>(total);
        });

        tablaAtencion.setRowFactory(tv -> new TableRow<AtencionMascota>() {
            @Override
            protected void updateItem(AtencionMascota item, boolean empty) {
                super.updateItem(item, empty);
                if (empty || item == null) {
                    setStyle("");
                } else {
                    switch (item.getEstado()) {
                        case "En espera":
                            setStyle("-fx-background-color: #78BFB5;");
                            break;
                        case "En proceso":
                            setStyle("-fx-background-color: #46A2AC;");
                            break;
                        case "Listo":
                            setStyle("-fx-background-color: #0E84A2;");
                            break;
                        case "Entregado":
                            setStyle("-fx-background-color: #006593;");
                            break;
                        default:
                            setStyle("");
                            break;
                    }
                }
            }
        });

        tablaAtencion.setItems(listaObservable);
    }

    private void configurarEventos() {
        rButtonBanoSanitario.setOnAction(e -> actualizarCamposPorTipo());
        rButtonCorteYEstilismo.setOnAction(e -> actualizarCamposPorTipo());

        btnGuardarOnAction.setOnAction(e -> guardarAtencion());
        btnEditarOnAction.setOnAction(e -> editarAtencion());
        btnEliminarOnAction.setOnAction(e -> eliminarAtencion());
        btnLimpiarOnAction.setOnAction(e -> limpiarFormulario());
        btnIrATutoresOnAction.setOnAction(e -> abrirVistaTutores());

        txtBuscarMascota.textProperty().addListener((obs, anterior, nuevoTexto) -> {
            filtrarTabla(nuevoTexto);
        });

        tablaAtencion.getSelectionModel().selectedItemProperty().addListener((obs, anterior, seleccionada) -> {
            if (seleccionada != null) {
                cargarDatosEnFormulario(seleccionada);
            }
        });
    }

    private void actualizarCamposPorTipo() {
        boolean esBano = rButtonBanoSanitario.isSelected();
        comboTipoShampu.setDisable(!esBano);
        checkBoxLimpiezaOidos.setDisable(!esBano);
        comboTipoCorte.setDisable(esBano);
        checkBoxCorteUñas.setDisable(esBano);
    }

    private void cargarTablaDesdeBD() {
        try {
            lista = atencionRepo.listar();
            listaObservable.clear();
            listaObservable.addAll(lista);
        } catch (Exception e) {
            mostrarEstado("Error al cargar atenciones: " + e.getMessage() , "#d32f2f");
        }
    }

    private void filtrarTabla(String texto) {
        listaObservable.clear();
        if (texto == null || texto.trim().isEmpty()) {
            listaObservable.addAll(lista);
            return;
        }

        String filtro = texto.trim().toLowerCase();
        for (AtencionMascota a : lista) {
            boolean porFicha = a.getCodigo().toLowerCase().contains(filtro);
            boolean porMascota = a.getNombreDeMascota().toLowerCase().contains(filtro);
            boolean porRut = a.getTutor().getRut().toLowerCase().contains(filtro);
            boolean porTutor = a.getTutor().getNombreTutor().toLowerCase().contains(filtro);

            if (porFicha || porMascota || porRut || porTutor) {
                listaObservable.add(a);
            }
        }
    }

    private AtencionMascota crearObjetoDesdeFormulario(String estado) throws SQLException {
        String codigo = txtFicha.getText().trim();
        String nombreMascota = txtNombreMascota.getText().trim();
        String fecha = txtFechaAtencion.getText().trim();
        String pelaje = comboPelaje.getValue();
        String rutTutor = txtRut.getText().trim();

        if (codigo.isEmpty() || nombreMascota.isEmpty() || fecha.isEmpty() || rutTutor.isEmpty()
                || txtPeso.getText().trim().isEmpty() || txtPrecioBase.getText().trim().isEmpty()) {
            throw new IllegalArgumentException("Todos los campos obligatorios deben estar completos.");
        }

        double peso = Double.parseDouble(txtPeso.getText().trim());
        int precioBase = Integer.parseInt(txtPrecioBase.getText().trim());

        Tutor tutor = tutorRepo.buscarTutorPorRut(rutTutor);
        if (tutor == null) {
            throw new IllegalArgumentException("No existe un tutor con RUT " + rutTutor + ". Regístralo en 'Ir al Tutor'.");
        }

        AtencionMascota atencion;
        if (rButtonBanoSanitario.isSelected()) {
            atencion = new BanoSanitario(
                    codigo, estado, fecha, nombreMascota, peso, precioBase, pelaje, tutor,
                    checkBoxLimpiezaOidos.isSelected(), comboTipoShampu.getValue()
            );
        } else {
            atencion = new CorteYEstilismo(
                    codigo, estado, fecha, nombreMascota, peso, precioBase, pelaje, tutor,
                    comboTipoCorte.getValue(), checkBoxCorteUñas.isSelected()
            );
        }

        atencion.CalculoDeAtencion(atencion.getPesoKg());
        return atencion;
    }

    private void guardarAtencion() {
        try {
            AtencionMascota nueva = crearObjetoDesdeFormulario("En espera");
            atencionRepo.agregar(nueva);
            cargarTablaDesdeBD();
            limpiarFormulario();
            mostrarEstado("Atención registrada!", "#2e7d32");
        } catch (NumberFormatException e) {
            mostrarEstado("El peso y el precio base deben ser números válidos.", "#d32f2f");
        } catch (IllegalArgumentException e) {
            mostrarEstado("Error de validación: " + e.getMessage(), "#d32f2f");
        } catch (Exception e) {
            mostrarEstado("Error al guardar: " + e.getMessage(), "#d32f2f");
        }
    }

    private void editarAtencion() {
        if (atencionSeleccionada == null) {
            mostrarEstado("Seleccione una fila de la tabla para editar.", "#d32f2f");
            return;
        }

        try {
            String nuevoEstado = comboEstado.getValue();

            int posicionActual = ESTADOS.indexOf(atencionSeleccionada.getEstado());
            int posicionNueva = ESTADOS.indexOf(nuevoEstado);

            if (posicionNueva < posicionActual || posicionNueva > posicionActual + 1) {
                String siguiente = ESTADOS.get(posicionActual + 1);
                throw new IllegalArgumentException("Regla R1: El estado solo puede avanzar a '" + siguiente + "'.");
            }

            AtencionMascota editada = crearObjetoDesdeFormulario(nuevoEstado);
            atencionRepo.actualizar(editada);
            cargarTablaDesdeBD();
            limpiarFormulario();
            mostrarEstado("Atención actualizada!", "#2e7d32");
        } catch (NumberFormatException e) {
            mostrarEstado("El peso y el precio base deben ser números válidos.", "#d32f2f");
        } catch (IllegalArgumentException e) {
            mostrarEstado("Error de validación: " + e.getMessage(), "#d32f2f");
        } catch (Exception e) {
            mostrarEstado("Error al editar: " + e.getMessage(), "#d32f2f");
        }
    }

    private void eliminarAtencion() {
        if (atencionSeleccionada == null) {
            mostrarEstado("Seleccione una fila de la tabla para eliminar.", "#d32f2f");
            return;
        }

        if ("Entregado".equals(atencionSeleccionada.getEstado())) {
            mostrarEstado("No se puede eliminar una atención ya entregada.", "#d32f2f");
            return;
        }

        Alert confirmacion = new Alert(Alert.AlertType.CONFIRMATION);
        confirmacion.setTitle("Confirmar eliminación");
        confirmacion.setHeaderText(null);
        confirmacion.setContentText("¿Deseas eliminar la ficha " + atencionSeleccionada.getCodigo() + "?");

        Optional<ButtonType> respuesta = confirmacion.showAndWait();
        if (respuesta.isPresent() && respuesta.get() == ButtonType.OK) {
            try {
                atencionRepo.eliminar(atencionSeleccionada.getCodigo());
                cargarTablaDesdeBD();
                limpiarFormulario();
                mostrarEstado("Atención eliminada!", "#2e7d32");
            } catch (Exception e) {
                mostrarEstado("Error al eliminar: " + e.getMessage(), "#d32f2f");
            }
        }
    }

    private void cargarDatosEnFormulario(AtencionMascota a) {
        atencionSeleccionada = a;
        txtFicha.setText(a.getCodigo());
        txtFicha.setDisable(true);
        txtNombreMascota.setText(a.getNombreDeMascota());
        txtFechaAtencion.setText(a.getFechaDeAtencion());
        txtPeso.setText(String.valueOf(a.getPesoKg()));
        txtRut.setText(a.getTutor().getRut());
        txtPrecioBase.setText(String.valueOf(a.getPrecio()));
        comboPelaje.setValue(a.getTipoDePelaje());

        if (a instanceof BanoSanitario) {
            BanoSanitario bano = (BanoSanitario) a;
            rButtonBanoSanitario.setSelected(true);
            comboTipoShampu.setValue(bano.getTipoDeShampoo());
            checkBoxLimpiezaOidos.setSelected(bano.getRequiereLimpiezaDeOidos());
        } else if (a instanceof CorteYEstilismo) {
            CorteYEstilismo corte = (CorteYEstilismo) a;
            rButtonCorteYEstilismo.setSelected(true);
            comboTipoCorte.setValue(corte.getEstiloCorte());
            checkBoxCorteUñas.setSelected(corte.isRequiereCortarUnas());
        }
        actualizarCamposPorTipo();

        boolean esEntregado = "Entregado".equals(a.getEstado());
        comboEstado.setValue(a.getEstado());
        comboEstado.setDisable(esEntregado);
        btnEditarOnAction.setDisable(esEntregado);
        btnEliminarOnAction.setDisable(esEntregado);
        mostrarEstado("Ficha " + a.getCodigo() + " seleccionada.", "#0288d1");
    }

    private void limpiarFormulario() {
        atencionSeleccionada = null;
        txtFicha.clear();
        txtFicha.setDisable(false);
        txtNombreMascota.clear();
        txtFechaAtencion.clear();
        txtPeso.clear();
        txtRut.clear();
        txtPrecioBase.clear();
        comboPelaje.setValue(null);
        comboTipoShampu.setValue(null);
        checkBoxLimpiezaOidos.setSelected(false);
        comboTipoCorte.setValue(null);
        checkBoxCorteUñas.setSelected(false);

        rButtonBanoSanitario.setSelected(true);
        actualizarCamposPorTipo();

        comboEstado.setValue("En espera");
        comboEstado.setDisable(true);
        btnEditarOnAction.setDisable(false);
        btnEliminarOnAction.setDisable(false);
        tablaAtencion.getSelectionModel().clearSelection();
        mostrarEstado("Campos listos para registros!", "#2e7d32");
    }

    // Abre tu ventana tutor-view.fxml tal como la tienes construida
    private void abrirVistaTutores() {
        try {
            FXMLLoader loader = new FXMLLoader(getClass().getResource(
                    "/com/example/estetica_canina_colita_feliz/views/tutor-view.fxml"));
            Scene scene = new Scene(loader.load());
            Stage stage = new Stage();
            stage.setTitle("Gestión de Tutores - Colita Feliz");
            stage.initModality(Modality.APPLICATION_MODAL);
            stage.setScene(scene);
            stage.showAndWait();
        } catch (Exception e) {
            mostrarEstado("No se pudo abrir la ventana de Tutores: " + e.getMessage(), "#d32f2f");
        }
    }
}