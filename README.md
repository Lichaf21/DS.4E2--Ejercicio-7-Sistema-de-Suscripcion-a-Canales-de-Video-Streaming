# DS.4E2--Ejercicio-7-Sistema-de-Suscripci-n-a-Canales-de-Video-Streaming

## Explicacion y Razonamiento de la Solucion

Para resolver este ejercicio de la plataforma de contenidos multimedia, aplique el patron Observer con filtrado por identificador de canal, permitiendo que los usuarios reciban unicamente alertas sobre los videos subidos por los creadores a los que siguen.

El razonamiento de la solucion fue el siguiente:

* La clase MetadatosVideo: Encapsula la informacion del contenido publicado (identificador del canal, titulo del video y duracion), cumpliendo con el requisito de transmitir una estructura unificada a los observadores.
* La interfaz (ObservadorCanal): Define el contrato comun mediante el metodo recibirNotificacionVideo que acepta un objeto MetadatosVideo.
* El Sujeto Central (PlataformaStreaming): Actua como un gestor de eventos indexado utilizando un mapa interno que relaciona cada identificador de canal con su lista de suscriptores. Posee metodos para suscribir, desvincular y publicar contenido. Al publicar un video, busca unicamente la lista de observadores asociada a ese canal y notifica a sus integrantes.
* El Observador Concreto (UsuarioSuscriptor): Implementa la interfaz para recibir alertas emergentes en su dispositivo segun los canales a los que este suscrito.

De este modo se logra una notificacion selectiva donde el sistema de canales administra las suscripciones por emisor sin acoplar la logica de publicacion con los detalles de cada usuario.

<img width="1067" height="802" alt="image" src="https://github.com/user-attachments/assets/b1c98579-0fbc-4c8d-9e3a-4c2f9530f97e" />
