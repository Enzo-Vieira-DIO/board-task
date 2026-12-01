@echo off
REM Board Task - Kanban (Windows)

echo === Board de Tarefas - Kanban ===
echo Compilando e executando...
echo.

mvn clean compile exec:java -Dexec.mainClass=br.com.dio.Main -q

echo.
echo Execucao finalizada.
pause