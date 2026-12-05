Integrantes: Octavio Guerra y Juan Aguilar

Nombre del negocio y descripción: Colita Feliz es una estética canina peluquería canina que ofrece servicios de baño sanitario, corte de pelo y estética para mascotas actualmente anotan las atenciones en planillas sueltas, lo que genera errores al sumar adicionales y dificultad para informar a los tutores cuando su mascota está lista. Necesitan una aplicación de escritorio para registrar las atenciones, calcular el valor según el servicio y hacer seguimiento de su estado.

Elemento Principal, datos comunes y sus tipos (C1):
Clase abstracta (AtencionMascota): Precio base ($10.000 a $40.000), fecha de atención, nombre de mascota, peso en kg (1 a 60) y tipo de pelaje (corto, medio, largo).
  1-Clase hija: Baño Sanitario: Tipo de champú (hipoalergénico o antipulgas) y requiere limpieza de oídos (Sí / No).
  2-Clase hija: Corte y Estilismo: Estilo de corte (raza o verano) y requiere corte de uñas (Sí / No).

Valor calculado y regla de cálculo de cada tipo (C2):
 Valor calculado: Método llamado “CalculoDeAtencion()” que se usará en las demás clases para calcular el costo de su tipos de limpieza:
1-Baño Sanitario: $14.000 base más $3.000 si usa champú antipulgas.
2-Corte y Estilismo: $20.000 base más $2.500 si incluye corte de uñas.

Comportamiento común y tipos que comparten (C3):
 Comportamiento común: interfaz (Agendable) con el método calcularDuracionMinutos()

Entidad relacionada (C4) - Tutor:
Una clase aparte de las demás con sus propios datos como RUT, nombre completo
teléfono de 9 dígitos. Un tutor puede tener varias mascotas atendidas.

Identificador único: formato y ejemplos válidos (C5):
o (C5) Identificador único: Código de ficha con formato PEL- seguido de 4 dígitos (ejemplos válidos: PEL-0015, PEL-3490).

Valores del estado (C6): 
Estados de la mascota durante el proceso de cuidados que se actualizarán En espera, En baño/corte, Listo y Entregado.

Límites para clases relacionadas:
R2: Tutor: Como máximo el tutor podrá tener 4 mascotas entre los dos diferentes servicios
esto se podrá verificar por medio de su Rut, que se le pedirá cada vez que ingrese a una
mascota.
R3: Baño Sanitario: Máximo 8 baños sanitarios y 5 cortes y estilismos que no estén en 
estado "Entregado" (o sea, En espera, En baño/corte o Listo)
