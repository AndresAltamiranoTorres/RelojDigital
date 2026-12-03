# ⏰ RelojDigitalBean

**RelojDigitalBean** es un componente Java Bean desarrollado en Java Swing que permite incorporar un reloj digital en interfaces gráficas Java.

Permite visualizar la hora actual, seleccionar entre formato de 12 y 24 horas y configurar una alarma personalizada que genera un evento cuando llega la hora establecida.

---

## 🚀 Características

- 🕒 Visualización de la hora actual.
- 🔄 Actualización automática cada segundo.
- 🕛 Formato de 12 horas (AM/PM).
- 🕐 Formato de 24 horas.
- 🔔 Activación y desactivación de alarma.
- ⏰ Configuración de hora y minutos.
- 💬 Mensaje personalizado al activarse la alarma.
- 📢 Sistema de eventos mediante `EventObject` y `EventListener`.
- 🎨 Personalización del tamaño y estilo de la fuente.

---

## 🛠️ Tecnologías utilizadas

- Java 21
- Java Swing
- Java Beans
- Maven
- NetBeans IDE

---

## 📂 Estructura del proyecto

```text
RelojDigitalBean/
│
├── pom.xml
│
└── src/
    └── main/
        └── java/
            └── com/
                └── altamirano/
                    └── altamirano_torres_andres_di03_assignment/
                        └── relojdigital/
                            ├── RelojDigitalBean.java
                            ├── AlarmaEvent.java
                            └── AlarmaListener.java

## ⚙️ Propiedades del componente

El componente dispone de las siguientes propiedades, accesibles mediante sus métodos getter y setter:

| Propiedad | Tipo | Descripción |
|---|---|---|
| `formatoHoras` | `boolean` | Selecciona el formato de 12 o 24 horas. |
| `alarmaActiva` | `boolean` | Activa o desactiva la alarma. |
| `hora` | `int` | Establece la hora de la alarma (0-23). |
| `minutos` | `int` | Establece los minutos de la alarma (0-59). |
| `texto` | `String` | Define el mensaje que se mostrará cuando suene la alarma. |

---

## 🔔 Sistema de eventos

El componente incorpora un sistema de eventos personalizado para notificar cuándo se alcanza la hora configurada de la alarma.

Está formado por tres elementos:

- **AlarmaEvent:** clase que hereda de `EventObject` y almacena el mensaje de la alarma.
- **AlarmaListener:** interfaz que define el método `alarmaActivada()`.
- **RelojDigitalBean:** comprueba la hora configurada y notifica a los listeners cuando se activa la alarma.

### Métodos disponibles

| Método | Descripción |
|---|---|
| `addAlarmaListener()` | Registra un listener para recibir eventos de alarma. |
| `removeAlarmaListener()` | Elimina un listener registrado. |

---

## 📦 Instalación

Para utilizar el componente en otro proyecto Maven, primero hay que instalarlo en el repositorio local de Maven.

### 1. Instalar el componente

Desde NetBeans, abrir el proyecto y ejecutar:

**Clean and Build**

También se puede utilizar la terminal:

```bash
mvn clean install
