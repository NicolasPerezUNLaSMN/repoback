# 🌤️ AWS Monitor - Monitoreo de Estación Meteorológica Automática

Este servicio está diseñado para  obtener los datos de una Estación Meteorológica Automática (AWS) y almacenarlos en una base de datos MySQL.

## ✨ Características Principales

- Monitoreo continuo de la estación meteorológica
- Almacenamiento automático de datos en MySQL
- Manejo de errores y reconexión automática
- Sistema de logging para los eventos
- Configuración de variables en archivo TOML

## 📋 Requisitos Previos

- Python 3.x
- Acceso a una estación meteorológica automática
- Acceso a una base de datos MySQL (table message)

## ⚙️ Configuración

El servicio utiliza un archivo de configuración `config.toml` que lleva las variables
a utilizar en el script.

1. Variables [aws] relacionadas a la estación meteorologica.
    - host -> URL para acceder al los datos de la estación.
    - query_frequency_seconds -> cada cuantos segundos obtener los datos.
    - station_id -> ID de la estación en la tabla stations. Es imporante este valor
    para manter asociados los datos de la estacion con la que corresponde.

2. Variables [database] asociadas a la conexion con la base de datos MySQL.

3. Variables de [logging] para mantener un monitoreo del servicio.
    - log_file -> Nombre del archivo
    - testing -> Por defecto el "False" pero puede utilizarse en "True" y el servicio se ejecutará una sola vez
    para testear el import de módulos, conexion a la estacion y base de datos.

## 🚀 Instalación
- Crear y activar el entorno virtual, instalar dependencias y correrlo.
1. Crear:
```bash
python -m venv venv
```
2. Activar:
   - Windows:  
   ```bash
   venv\Scripts\activate
   ```
   - Linux / MacOS:
   ```bash
   source venv/bin/activate
   ```

3. Actualizar pip:
```bash
python -m pip install --upgrade pip
```

4. Instalar dependencias:
```bash
pip install -r requirements.txt
```

## 💻 Uso

1. Asegúrate de que el entorno virtual esté activado
2. Configura el archivo `config.toml` con tus parámetros
3. Ejecuta el servicio:
```bash
python main.py
```

## 🗄️ Estructura de la Base de Datos

El servicio utiliza una tabla `message` con la siguiente estructura:
- ID (autoincremental)
- created_at (timestamp con zona horaria de Argentina)
- aws_data (datos de la estación meteorológica)
- station_id (identificador de la estación)

## 📝 Logging

El servicio genera logs detallados que incluyen:
- Información sobre las conexiones exitosas
- Errores de conexión
- Estado de las inserciones en la base de datos

Los logs se almacenan en el archivo especificado en la configuración (por defecto: `fitba-aws-monitor.log`).
