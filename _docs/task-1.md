




## Tooling requirements

Postgres database
Use the latest version of all libraries and tooling Gradle, JVM etc
simple frontend + Backend integration

## Project
Make a spring boot app that has a page that:
1. Displays a button to load products. When the button is clicked, it fetches products from a Postgres database and displays them in a table.
2. The DB has been populated with a scheduled job that fetches products details from https://famme.no/products.json. Limit number of products you save to 50.
- Note that one product can have multiple variants, so the json response from that endpoint does not necessarily translate cleanly to one database table.
- Solution: JSONB or multiple tables with foreign keys.
- You also don’t need to save all the fields from the json response, only the ones you think is most relevant. Choose a few 3-5 fields at most to make your life easy.
3. Lets you add a new product via a form, which is then saved to the database and updates the table without a page reload.

## Tips:
1. Use flyway for database migrations (initial table setup).
2. Use initialDelay=0, to make the scheduled job run immediately at startup.

## Important:
1. Make the table nice
2. Use Web awesome for components like buttons
3. Use HTMX to update the table without a full page reload

## So the website would be something like:
1. header
2. button to load products into UI
3. table with products
4. Form to add new products (can maybe show up after table is loaded). Again, using HTMX to update the table without a full page reload.