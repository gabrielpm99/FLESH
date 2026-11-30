JAVAC ?= javac
JAVA ?= java
JAR ?= jar
BUILD_DIR ?= bin
JAR_FILE ?= FLESH.jar
ENTRY_POINTS := src/Main.java src/test/MainTest.java

.PHONY: all compile jar run debug test clean

all: compile

ifeq ($(OS),Windows_NT)
ifeq ($(SHELL),)

$(BUILD_DIR):
	if not exist "$(BUILD_DIR)" mkdir "$(BUILD_DIR)"

compile: $(BUILD_DIR)
	$(JAVAC) -d "$(BUILD_DIR)" -sourcepath src $(ENTRY_POINTS)

clean:
	if exist "$(BUILD_DIR)" rmdir /s /q "$(BUILD_DIR)"
	if exist "$(JAR_FILE)" del /q "$(JAR_FILE)"

else

$(BUILD_DIR):
	mkdir -p "$(BUILD_DIR)"

compile: $(BUILD_DIR)
	$(JAVAC) -d "$(BUILD_DIR)" -sourcepath src $(ENTRY_POINTS)

clean:
	rm -rf "$(BUILD_DIR)"
	rm -f "$(JAR_FILE)"

endif
else

$(BUILD_DIR):
	mkdir -p "$(BUILD_DIR)"

compile: $(BUILD_DIR)
	$(JAVAC) -d "$(BUILD_DIR)" -sourcepath src $(ENTRY_POINTS)

clean:
	rm -rf "$(BUILD_DIR)"
	rm -f "$(JAR_FILE)"

endif

jar: compile
	$(JAR) cfe "$(JAR_FILE)" Main -C "$(BUILD_DIR)" .

run: jar
	$(JAVA) -jar "$(JAR_FILE)"

debug: jar
	$(JAVA) -jar "$(JAR_FILE)" --debug

test: compile
	$(JAVA) -ea -cp $(BUILD_DIR) test.MainTest
