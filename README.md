# The recipe counter

Resize a black bean and rice bowl for a household of one to twelve people. All weights are in grams so the grocery list and preparation steps stay easy to compare.

## Run the demo

Use JDK 21 and Maven 3.9+ from this directory. The first build needs Maven Central.

```sh
mvn verify
java -jar target/spring5-recipe-app-0.0.1-SNAPSHOT.jar
```

Open [the local app](http://127.0.0.1:8080/). Press Ctrl+C to stop. If port 8080 is busy, append `--server.port=8081` to the Java command and use the new port.

| Try | What to look for |
| --- | --- |
| Open the page | Two servings show 300 g of cooked rice and 200 g of cooked beans. |
| Enter `4` and select **Scale recipe** | The same bowl now uses 600 g of rice and 400 g of beans. |
| Open [an invalid quantity](http://127.0.0.1:8080/?servings=13) | A range message replaces the ingredients. **Reset** restores two servings. |

## Scale a recipe in Chrome

With Chrome installed, run the [Selenium walkthrough](src/test/java/guru/springframework/BrowserTourIT.java) from the repository root.

```sh
mvn -Dtest=BrowserTourIT -Ddemo.visible=true test
```

The test starts a separate loopback server on a temporary port and opens a fresh Chrome session. Use the servings field, compare weights for two and four people, then restore the default. It pauses for two seconds at each checkpoint in visible mode and closes the browser afterward. The test switches from a desktop window to a narrow window and checks for page overflow.

`mvn verify` runs the same checks headlessly with Maven Failsafe. Results appear under `target/failsafe-reports/`. For the first run, install a matching ChromeDriver on your PATH or allow Selenium Manager to fetch one. Use `mvn test` for the browser-free unit and MVC suite.

## How it works

Each ingredient starts with a fixed weight for one serving. Every request multiplies those original values, so repeated adjustments never compound. The server enforces whole numbers from 1 to 12. Malformed numeric input returns HTTP 400.

- [PortionCalculator](src/main/java/guru/springframework/PortionCalculator.java) contains the domain rules. [The controller](src/main/java/guru/springframework/PortionCalculatorController.java) handles requests and supplies view data.
- [The page](src/main/resources/templates/index.html) uses Thymeleaf and [local CSS](src/main/resources/static/app.css). It supports keyboard input and small screens without client-side JavaScript, external fonts or tracking.
- The default listener is loopback only. The demo runs without an account or external database. Query strings may be stored in browser history, so use fictional examples.

## Verification

- Run `mvn test` for [unit tests](src/test/java/guru/springframework/PortionCalculatorTest.java) and [HTTP rendering tests](src/test/java/guru/springframework/Spring5RecipeAppApplicationTests.java).
- Run `mvn verify` to package the app and check both Java source sets with PMD. Compilation warnings fail the build.
- [GitHub Actions](.github/workflows/monthly-security.yml) checks pull requests and pushes to `master` with actionlint, template parsing, Stylelint and Maven verification. Monthly scans cover Git history, source and dependencies. Dependabot opens separate dependency proposals.
- With Node 24 installed, run `npx --yes --ignore-scripts stylelint@18.3.0 "src/main/resources/static/**/*.css"` to reproduce the CSS check.

## Scope and maintenance

The original Spring Framework Guru recipe course is preserved on its lesson branches. The default branch uses Java 21 and Spring Boot 4.2.1. This small calculator has no account, saved recipes or nutrition estimates. A future recipe editor would need ownership and persistence rules first.

## Check the packaged libraries

After a clean build, run `bash scripts/check-runtime.sh target` with Trivy 0.77.0 and jq installed. The [script](scripts/check-runtime.sh) copies one executable JAR to a temporary directory and checks its nested Spring Boot libraries. It fails on an incomplete scan, missing package evidence or any fixable high or critical finding. If several versions are present, clean the output and build again.

CI verifies the scanner download against its SHA-256 digest and runs the same check after the tests. Only counts are printed. A successful run covers recognized packages in the executable at scan time. Test tools and build plugins are outside this artifact check.
