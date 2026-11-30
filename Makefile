JAVAC ?= javac
JAVA ?= java
BUILD_DIR ?= bin
SOURCES := $(shell find src -type f -name '*.java')

.PHONY: all compile run debug test clean

all: compile

compile:
	mkdir -p $(BUILD_DIR)
	$(JAVAC) -d $(BUILD_DIR) $(SOURCES)

run: compile
	$(JAVA) -cp $(BUILD_DIR) Main

debug: compile
	$(JAVA) -cp $(BUILD_DIR) Main --debug

test: compile
	$(JAVA) -ea -cp $(BUILD_DIR) test.MainTest

clean:
	rm -rf $(BUILD_DIR)
