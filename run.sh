#/usr/bin/env bash

javac -d "$PWD" $(find src/main/java -name '*.java')
java -jar plantuml-1.2025.10.jar -Djava.awt.headless=true UML.puml \
UML_CR_Sequence.puml -DPLANTUML_LIMIT_SIZE=8192
