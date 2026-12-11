package com.example.estetica_canina_colita_feliz.controller;

import com.example.estetica_canina_colita_feliz.dao.AtencionMascotaDaoMySql;
import com.example.estetica_canina_colita_feliz.dao.TutorDaoMySql;
import com.example.estetica_canina_colita_feliz.model.AtencionMascota;
import com.example.estetica_canina_colita_feliz.model.Tutor;
import com.example.estetica_canina_colita_feliz.repository.AtencionMascotaRepository;
import com.example.estetica_canina_colita_feliz.repository.TutorRepository;
import javafx.collections.FXCollections;
import javafx.fxml.FXML;
import javafx.scene.Node;
import javafx.scene.control.*;
import javafx.scene.control.cell.PropertyValueFactory;
import javafx.stage.Stage;

import javafx.event.ActionEvent;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

public class TutorController {

    // Los FXML de TextField
    @FXML
    private TextField txtBuscarRut;

    @FXML
    private TextField txtNameTutor;

    @FXML
    private TextField txtTelefonoTutor;


    //Label

    @FXML
    private Label lblEstadoTutor;



    //Los FXML de Tablas y columnas

    @FXML
    private TableView<AtencionMascota> tablaMascotas;

    @FXML
    private TableColumn<AtencionMascota, String> colFicha;

    @FXML
    private TableColumn<AtencionMascota, String> colNombreMascota;

    @FXML
    private TableColumn<AtencionMascota, String> colServicio;

    @FXML
    private TableColumn<AtencionMascota, String> colEstado;

    @FXML
    private TableColumn<AtencionMascota, String> colAtencion;

    //----

    @FXML
    private Button btnVolverOnAction;

    @FXML
    private Button btnBuscarOnAction;

    @FXML
    private Button btnGuardarTutorOnAction;

    @FXML
    private Button btnLimpiarOnAction;




    @FXML
    public void initialize(){
        colFicha.setCellValueFactory(new PropertyValueFactory<>("codigo"));
        colNombreMascota.setCellValueFactory(new PropertyValueFactory<>("nombreDeMascota"));
        colServicio.setCellValueFactory(new PropertyValueFactory<>("nombreTipoServicio"));
        colEstado.setCellValueFactory(new PropertyValueFactory<>("estado"));
        colAtencion.setCellValueFactory(new PropertyValueFactory<>("fechaDeAtencion"));



    }

    //---

    private final TutorRepository tutorRepo = new TutorRepository(new TutorDaoMySql());
    private final AtencionMascotaRepository atencionRepo = new AtencionMascotaRepository(new AtencionMascotaDaoMySql());

    //Utilizacion del label para mensajes

    private void mostrarEstado(String mensaje, String colorHex) {
        lblEstadoTutor.setText(mensaje);
        lblEstadoTutor.setStyle("-fx-text-fill: " + colorHex + "; -fx-font-weight: bold;");
    }

    // Los FXML de Button

    @FXML
    protected void btnBuscarOnAction(){
        String rut = txtBuscarRut.getText().trim();
        if(rut.isEmpty()){
            mostrarEstado("Por favor, ingrese un RUT para buscar.", "#d32f2f");
            return;
        }

        try{
            Tutor tutorEncontrado = tutorRepo.buscarTutorPorRut(rut);

            if(tutorEncontrado != null){    //aqui se rellena los campos con los datos del tutor
                txtNameTutor.setText(tutorEncontrado.getNombreTutor());
                txtTelefonoTutor.setText(String.valueOf(tutorEncontrado.getTelefono()));

                int cantidadMascotas = tutorRepo.contarMascotaPorTutor(rut);

                if(cantidadMascotas>=4){    //mostramos un mensaje con el label, con advertencia que ya llegó al limite de mascotas y con rojo
                    mostrarEstado("Tutor encontrado: " + tutorEncontrado.getNombreTutor() + " -Limite de Mascotas alcanzado (4/4)" , "#d32f2f");

                }
                else {    //sino mostramos un mensaje con el tutor encontrado, con su nombre y la cantidad de mascotas registradas de 4 y en verde por aún no superar los limites
                    mostrarEstado("Tutor encontrado: " + tutorEncontrado.getNombreTutor() + " Mascotas registradas: " + cantidadMascotas + "/4" , "#2e7d32");

                }

                //Creacion de listas para mostrar las atenciones a nombre del tutor
                List<AtencionMascota> todasLasAtenciones = atencionRepo.listar();
                List<AtencionMascota> atencionesDelTutor = new ArrayList<>();

                for(AtencionMascota atencion : todasLasAtenciones){
                    if(atencion.getTutor() != null && atencion.getTutor().getRut().equalsIgnoreCase(rut)){
                        atencionesDelTutor.add(atencion);
                    }
                }

                tablaMascotas.setRowFactory(tv -> new TableRow<AtencionMascota>() {
                    @Override
                    protected void updateItem(AtencionMascota item, boolean empty) {
                        super.updateItem(item, empty);
                        if (empty || item == null) {
                            setStyle("");
                        } else {
                            switch (item.getEstado()) {
                                case "En espera":
                                    setStyle("-fx-background-color: #FFF9C4;");
                                    break;
                                case "En proceso":
                                    setStyle("-fx-background-color: #BBDEFB;");
                                    break;
                                case "Listo":
                                    setStyle("-fx-background-color: #C8E6C9;");
                                    break;
                                case "Entregado":
                                    setStyle("-fx-background-color: #E0E0E0;");
                                    break;
                                default:
                                    setStyle("");
                                    break;
                            }
                        }
                    }
                });

                    //visualizacion de las mascotas al nombre del tutor registrado con sus correspondidos colores
                tablaMascotas.setItems(FXCollections.observableArrayList(atencionesDelTutor));

            }
            else{         //Si no hay un tutor registrado, se lanza este mensaje invitandolo a registrar sus datos para guardar, y el color del label en azul
                mostrarEstado("Tutor no registrado, Puede registrarse con sus datos y hacer click en guardar!.", "#0288d1");
                txtNameTutor.clear();
                txtTelefonoTutor.clear();
                txtNameTutor.requestFocus();         // RequestFocus sirve para dejar dentro de ese campo de texto sin que lo seleccionen
            }


        } catch (RuntimeException | SQLException e) {
            mostrarEstado("Error al consultar la base de datos , Razón: " +e.getMessage() ,"#d32f2f" );
        }


    }


    @FXML
    protected void btnVolverOnAction(ActionEvent event){
        Stage stageActual = (Stage) ((Node) event.getSource()).getScene().getWindow();
        stageActual.close();
    }


    @FXML
    protected void btnGuardarTutorOnAction(){
        String rut = txtBuscarRut.getText().trim();
        String nombre = txtNameTutor.getText().trim();
        String telefonoStr = txtTelefonoTutor.getText().trim();

        if (rut.isEmpty() || nombre.isEmpty() || telefonoStr.isEmpty()) {       //Si alguno de los campos estan vacios lanzamos un estado en el label en rojo
            mostrarEstado("Todos los campos son obligatorios para registrar un tutor.", "#d32f2f");
            return;
        }
        try{
            int telefono = Integer.parseInt(telefonoStr);

            Tutor nuevoTutor = new Tutor(nombre, rut, telefono);

            tutorRepo.agregarTutor(nuevoTutor);

            mostrarEstado("Tutor registrado!.", "#2e7d32");
        }
        catch (NumberFormatException e) {
            mostrarEstado("El telefono debe contener unicamente numeros.", "#d32f2f");


        } catch (IllegalArgumentException e) {
            mostrarEstado("Error de validación: " + e.getMessage(), "#d32f2f");


        } catch (Exception e) {
            mostrarEstado("Error al guardar: " + e.getMessage(), "#d32f2f");


        }

    }


    @FXML
    protected void btnLimpiarOnAction(){
        txtBuscarRut.clear();
        txtNameTutor.clear();
        txtTelefonoTutor.clear();
        txtBuscarRut.requestFocus();
        mostrarEstado("Campos listos para registros!", "#ADEBB3");

    }























}
