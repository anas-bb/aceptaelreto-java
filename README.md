# Soluciones de Acepta el Reto en Java

Repositorio personal con soluciones propias a problemas de [¡Acepta el reto!](https://aceptaelreto.com/), escritas en Java.

Los directorios usan el número y el título oficial de cada problema. Cada solución conserva el nombre de archivo y de clase que ya tenía; la documentación oficial del juez permite cualquier nombre de clase pública sin tildes y exige un `main` público y estático. No se copian los enunciados: la tabla enlaza a las páginas oficiales.

Problemas con veredicto confirmado por mí: <!-- TOTAL_START -->
4
<!-- TOTAL_END -->

<!-- TABLE_START -->
| Nº | Título | Enunciado | Lenguaje | Estado | Fecha de resolución |
|---:|---|---|---|---|---|
| 0100 | Constante de Kaprekar | [Enunciado](https://aceptaelreto.com/problem/statement.php?id=100) | Java | Accepted | — |
| 0116 | ¡Hola mundo! | [Enunciado](https://aceptaelreto.com/problem/statement.php?id=116) | Java | Accepted | — |
| 0148 | Nochevieja | [Enunciado](https://aceptaelreto.com/problem/statement.php?id=148) | Java | Accepted | — |
| 0650 | Oferta 3x2 | [Enunciado](https://aceptaelreto.com/problem/statement.php?id=650) | Java | Accepted | — |
<!-- TABLE_END -->

## Estructura

- Una carpeta por problema, con número de cuatro cifras y título normalizado para el nombre de carpeta.
- `problems.json` contiene los datos de la tabla.
- `scripts/update_readme.py` regenera el total y la tabla del README.

## Actualizar el README

Tras editar `problems.json`, ejecuta desde la raíz:

```bash
python scripts/update_readme.py
```
