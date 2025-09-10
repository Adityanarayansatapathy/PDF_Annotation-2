
PDF Annotation Fetch & Highlight Demo
- backend: Spring Boot app with POST /app_admin/api/fetch-create-table/ (returns static demo JSON)
- frontend: Angular app that fetches annotations and highlights bounding boxes on page images stored under /storage/{pdfId}/page-{n}.png

Unzip and run backend with Maven; run frontend with npm/ng serve. Update backend application.properties DB credentials if needed.
