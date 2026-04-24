# Solucion POO Cafeteria

Este material complementa el archivo de clase `POO.html` y deja una version completa del caso de la cafeteria.

## Que incluye

- `explicacion-linea-por-linea.md`: guia para entender el HTML y cada bloque Java del material.
- `src/cafeteria/*.java`: solucion completa de las tareas de consolidacion.
- `test/cafeteria/PruebasConsolidadas.java`: pruebas simples sin librerias externas.

## Como compilar

```powershell
cd "C:\Users\SAVC\Documents\Codex\2026-04-22-files-mentioned-by-the-user-poo\java-poo-cafeteria"
New-Item -ItemType Directory -Force out | Out-Null
javac -d out src\cafeteria\*.java test\cafeteria\PruebasConsolidadas.java
```

## Como ejecutar la demo

```powershell
java -cp out cafeteria.App
```

## Como ejecutar las pruebas

```powershell
java -cp out cafeteria.PruebasConsolidadas
```
