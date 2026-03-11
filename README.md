# 💱 Conversor de Monedas - Challenge Alura

¡Bienvenida a mi **Conversor de Monedas**! Este proyecto es una aplicación de consola en Java que realiza conversiones de divisas en tiempo real consumiendo los datos de la [ExchangeRate-API](https://www.exchangerate-api.com/).

---

## 🚀 Funcionalidades
El sistema cuenta con un menú interactivo que permite realizar las siguientes conversiones (y viceversa):

* 🇺🇸 Dólar (USD) ➔ 🇦🇷 Peso Argentino (ARS)
* 🇺🇸 Dólar (USD) ➔ 🇧🇷 Real Brasileño (BRL)
* 🇺🇸 Dólar (USD) ➔ 🇵🇪 Sol Peruano (PEN)

El programa se encarga de:
1. Leer la opción y el monto ingresado por el usuario.
2. Hacer una solicitud HTTP a la API con la moneda base.
3. Analizar (parsear) la respuesta JSON obtenida.
4. Calcular y mostrar el valor convertido en la consola.


## ⚙️ Configuración y Uso
Si deseas descargar y probar este proyecto en tu entorno local:

1. Clona este repositorio.
2. Consigue tu propia API Key gratuita en [ExchangeRate-API](https://www.exchangerate-api.com/).
3. Abre la clase `Principal.java` y reemplaza la variable `apiKey` con tu clave personal:
   ```java
   String apiKey = "TU_API_KEY_AQUI";
    ```
## Screens
<img width="1821" height="744" alt="image" src="https://github.com/user-attachments/assets/f711f58f-0efa-4549-b418-93a11baa8fd4" />
