# Preguntas frecuentes en entrevistas — QA automatizado (Serenity BDD, Cucumber, Java, Gradle)

## Serenity BDD y patrón Screenplay

1. ¿Qué es el patrón Screenplay y en qué se diferencia del Page Object clásico?
2. Explique el rol del **Actor**, **Task**, **Question** y **Ability** en Serenity.
3. ¿Cuándo usaría una **Interaction** frente a una **Task**?
4. ¿Qué hace `OnStage.setTheStage(new OnlineCast())` en los hooks de Cucumber?
5. ¿Cómo se inyecta el WebDriver en Serenity 4 sin `@Managed` en cada step?
6. ¿Qué ventaja aporta `Target.the(...).located(By...)` frente a localizar elementos solo en Page Objects?
7. ¿Cómo genera Serenity el reporte HTML y qué tarea Gradle lo produce?

## Cucumber y Gherkin

8. ¿Para qué sirve `# language: es` en un archivo `.feature`?
9. ¿Qué es el **glue** en `@CucumberOptions` y qué pasa si falta un paquete?
10. Diferencie `@Before` de Cucumber y `@Before` de JUnit en este contexto.
11. ¿Cómo mapea Cucumber una tabla de ejemplos a un `List<Modelo>` en los step definitions?
12. ¿Qué es `UndefinedStepException` y cómo se resuelve?
13. ¿Por qué usar `snippets = CAMELCASE` en proyectos Java?

## Selenium y aplicaciones web modernas (SPA)

14. ¿Cuándo usar espera explícita (`WebDriverWait`) vs implícita?
15. ¿Cómo manejar un modal que intercepta clics (`ElementClickInterceptedException`)?
16. ¿Qué estrategia aplicaría en una SPA Next.js con hidratación lenta?
17. ¿Por qué es preferible `aria-checked` en filtros tipo checkbox accesibles?
18. ¿Cómo validaría resultados sin depender de un conteo fijo de registros?

## Gradle y ejecución

19. ¿Qué hace el plugin `serenity-gradle-plugin`?
20. Explique `finalizedBy("aggregate")` en la tarea `test`.
21. ¿Cómo ejecutar un solo runner o escenario con tags (`@betowa`)?
22. ¿Qué propiedades JVM (`--add-opens`) se usan y por qué en Java 11+?

## Diseño de pruebas y buenas prácticas

23. ¿Cómo aplicaría el principio de responsabilidad única en la capa de automatización?
24. ¿Dónde ubicaría validación de inputs: step definition, task o modelo?
25. ¿Cómo mantener selectores estables en un portal como Betowa (`id="filter-duration-48"`)?
26. ¿Qué criterios usaría para decidir entre prueba E2E UI y prueba de API?
27. ¿Cómo estructuraría un pipeline CI para pruebas Serenity con Chrome headless?

## Caso práctico Betowa (este proyecto)

28. ¿Por qué cerrar primero banners promocionales antes de navegar a la oferta?
29. ¿Por qué los filtros Presencial + Tecnólogo + 48 h no están disponibles en la oferta Virtual (`modality=V`)?
30. ¿Cómo comprobaría que cada tarjeta de programa cumple los tres filtros aplicados?
31. ¿Qué riesgos hay si el portal cambia los `id` de los filtros y cómo mitigarlos?
32. Describa el flujo completo del escenario `FiltrarOfertaPresencial.feature` de principio a fin.

## Respuestas orientativas (resumen)

- **Screenplay**: el actor ejecuta tareas y verifica preguntas; escala mejor que Page Objects monolíticos.
- **Glue**: enlaza steps Gherkin con métodos Java; debe incluir `stepdefinitions` y `hooks`.
- **Modales Betowa**: cerrar overlays en orden evita clics interceptados.
- **Filtros**: mapear etiquetas de negocio a `#filter-*` centraliza cambios del DOM.
- **Ejecución**: `./gradlew clean test --tests "com.empresa.qabdd.runners.BetowaRunnerTest"` y `./gradlew aggregate`.
