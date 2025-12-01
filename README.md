📚 Registro y Cálculo de Notas (Java)

Una aplicación de consola en Java diseñada para gestionar las calificaciones de un alumno. Permite introducir notas, validarlas robustamente y calcular estadísticas finales como el promedio y el estado de aprobación del curso.

🚀 Características

    Entrada de datos robusta: Valida que el usuario introduzca números y no texto, evitando que el programa se cierre por errores (InputMismatchException).

    Validación de rangos:

        Número de asignaturas limitado entre 1 y 10.

        Notas limitadas estrictamente entre 0.0 y 10.0.

    Cálculos automáticos:

        Promedio (Media aritmética).

        Conteo de asignaturas suspensas (nota < 5.0).

    Feedback inmediato: Muestra mensajes de error claros cuando los datos introducidos no son válidos.

📄 Estructura del Código

El código se organiza en tres bloques principales dentro del método main:

    Configuración y Validación Inicial: Bucle do-while para asegurar que el número de asignaturas sea correcto.

    Recolección de Datos: Bucle for para iterar por cada asignatura, validando cada nota individualmente.

    Procesamiento y Salida: Cálculo de la media, lógica de aprobado/suspenso e impresión de resultados.

🛠️ Qué me ha resultado más fácil y más difícil

Pude imaginarme el programa relativamente rápido con el uso de los bucles do-while, while y for.

Justo hace un par de semanas vimos en clase los Arrays y como se usan, me ha venido genial la práctica para terminar de aprenderlo y consolidarlo, ya que no terminaba de entenderlo.