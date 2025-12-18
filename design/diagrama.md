# LeadFlow AI - Diagrama
```mermaid
graph TD
    Start([Maria llena formulario web<br/>Lunes 9:30 AM]) --> Capture[Sistema captura datos<br/>Nombre, WhatsApp, Servicio]
    
    Capture --> Save[Guardar en Supabase<br/>Calcular Lead Score inicial]
    
    Save --> Score1{Lead Score<br/>Calculation}
    Score1 --> |Servicio +25<br/>Presupuesto +20<br/>Urgencia +10<br/>Facebook +15| Hot[Score: 70 pts<br/>Status: HOT]
    
    Hot --> WA1[WhatsApp automatico 1<br/>9:31 AM - 30 segundos despues]
    
    WA1 --> WA1Content[Hola Maria!<br/>Gracias por tu interes en ortodoncia<br/>Valoracion GRATUITA disponible<br/>Manana 4pm o Miercoles 10am]
    
    WA1Content --> Wait1[Esperar respuesta<br/>Sistema monitorea]
    
    Wait1 --> Response1{Maria responde?<br/>9:45 AM}
    
    Response1 --> |SI - 15 mins despues| Score2[Score +30 pts<br/>Total: 100 pts<br/>Respuesta rapida]
    
    Score2 --> Notify1[Notificacion a Admin<br/>Lead HOT respondio]
    
    Notify1 --> Extract[Claude AI extrae info<br/>Quiere: Miercoles 10am<br/>Pregunta: Precio]
    
    Extract --> WA2[WhatsApp automatico 2<br/>9:46 AM]
    
    WA2 --> WA2Content[Perfecto Maria!<br/>Ya te aparte miercoles 10am<br/>Invisalign: 38-45K<br/>Brackets: 28-35K<br/>Incluye TODO + MSI]
    
    WA2Content --> Wait2[Maria da like<br/>Score +5 pts]
    
    Wait2 --> Schedule1[Sistema programa<br/>seguimientos automaticos]
    
    Schedule1 --> Remind1[Recordatorio 24h antes<br/>Martes 10:00 AM]
    
    Remind1 --> Remind1Content[Buenos dias Maria<br/>Manana nos vemos 10am<br/>Necesitas INE<br/>Llegar 10 mins antes]
    
    Remind1Content --> Remind2[Recordatorio dia de cita<br/>Miercoles 9:30 AM]
    
    Remind2 --> Remind2Content[Buenos dias Maria<br/>Tu cita es en 30 minutos<br/>Te esperamos 10:00 AM<br/>Av Insurgentes Sur 1234]
    
    Remind2Content --> Attend{Maria asiste?<br/>Miercoles 10:00 AM}
    
    Attend --> |SI| Score3[Score +50 pts<br/>Total: 155 pts<br/>Status: ATTENDED]
    
    Score3 --> Update1[Admin marca asistencia<br/>en Dashboard]
    
    Update1 --> PostWA[WhatsApp post-cita<br/>Miercoles 11:30 AM]
    
    PostWA --> PostContent[Gracias por venir Maria<br/>Plan de tratamiento PDF<br/>Invisalign: 14 meses, 42K<br/>PROMO: Kit gratis]
    
    PostContent --> Wait3[Esperar decision<br/>24 horas]
    
    Wait3 --> Response2{Maria responde?}
    
    Response2 --> |NO despues de 24h| Follow1[Seguimiento suave<br/>Jueves 2:00 PM]
    
    Follow1 --> Follow1Content[Hola Maria<br/>Decision importante<br/>Dudas sobre procedimiento?<br/>Sin presion]
    
    Follow1Content --> Wait4[Esperar respuesta]
    
    Wait4 --> Response3{Maria responde?<br/>Viernes 10:00 AM}
    
    Response3 --> |SI| Convert[Ya lo platique con mi esposo<br/>Queremos arrancar<br/>Cuando podemos volver?]
    
    Convert --> Score4[Score +50 pts<br/>Total: 200 pts<br/>Status: CONVERTED]
    
    Score4 --> Final[Lead convertido<br/>Valor: 42,000 MXN<br/>Tiempo: 5 dias<br/>Mensajes: 6 WhatsApps<br/>Open rate: 100%]
    
    Response1 --> |NO despues de 2h| Follow2[Seguimiento 1<br/>Lunes 6:00 PM]
    
    Follow2 --> Follow2Content[Hola Maria<br/>Dia ocupado?<br/>Caso similar al tuyo<br/>Invisalign en 14 meses<br/>Ver antes y despues?]
    
    Follow2Content --> Wait5[Monitorear respuesta]
    
    Wait5 --> CheckEngagement{Engagement?}
    
    CheckEngagement --> |Abre mensaje| Score5[+10 pts<br/>Sigue interesada]
    CheckEngagement --> |No abre| Score6[-5 pts<br/>Baja prioridad]
    
    Score5 --> Schedule2[Programar mas seguimientos]
    Score6 --> Schedule3[Seguimiento espaciado]
    
    Attend --> |NO| NoShow[Status: NO SHOW<br/>Score -20 pts]
    
    NoShow --> Recovery[Mensaje recuperacion<br/>Todo bien? Podemos reagendar]
    
    Response2 --> |SI antes de 24h| FastConvert[Conversion rapida<br/>Alta intencion]
    
    Response3 --> |NO despues de 3 dias| LongFollow[Seguimiento dia 7<br/>Oferta final con descuento]
    
    LongFollow --> LastChance{Responde?}
    LastChance --> |SI| Convert
    LastChance --> |NO| Lost[Status: LOST<br/>Mover a nurturing largo plazo]
    
    style Start fill:#4CAF50,color:#fff
    style Hot fill:#FF6B6B,color:#fff
    style Score2 fill:#FF6B6B,color:#fff
    style Score3 fill:#FF6B6B,color:#fff
    style Score4 fill:#FF6B6B,color:#fff
    style Final fill:#4CAF50,color:#fff,stroke:#2E7D32,stroke-width:3px
    style Convert fill:#4CAF50,color:#fff
    style Notify1 fill:#FFA726,color:#fff
    style NoShow fill:#757575,color:#fff
    style Lost fill:#757575,color:#fff
    style WA1 fill:#25D366,color:#fff
    style WA2 fill:#25D366,color:#fff
    style Remind1 fill:#25D366,color:#fff
    style Remind2 fill:#25D366,color:#fff
    style PostWA fill:#25D366,color:#fff
    style Follow1 fill:#25D366,color:#fff
    style Follow2 fill:#25D366,color:#fff
```