# Variables
JAVAC        = javac
SRC_DIR      = src
TEST_DIR     = test
CLASSES_DIR  = classes
JUNIT        = junit-console.jar

# Sources et tests
SRC_FILES = \
	$(SRC_DIR)/gameUtil/biome/*.java \
	$(SRC_DIR)/gameUtil/building/*.java \
	$(SRC_DIR)/gameUtil/cost/*.java \
	$(SRC_DIR)/gameUtil/item/*.java \
	$(SRC_DIR)/gameUtil/player/*.java \
	$(SRC_DIR)/gameUtil/listchooser/*.java \
	$(SRC_DIR)/gameUtil/listchooser/util/*.java \
	$(SRC_DIR)/gameUtil/objective/*.java \
	$(SRC_DIR)/action/*.java \
	$(SRC_DIR)/action/builder/*.java \
	$(SRC_DIR)/action/builder/placementRule/*.java \
	$(SRC_DIR)/map/*.java \
	$(SRC_DIR)/util/*.java \
	$(SRC_DIR)/game/*.java

TEST_FILES = \
	$(TEST_DIR)/gameUtil/biome/*.java \
	$(TEST_DIR)/gameUtil/building/*.java \
	$(TEST_DIR)/gameUtil/cost/*.java \
	$(TEST_DIR)/gameUtil/item/*.java \
	$(TEST_DIR)/gameUtil/objective/*.java \
	$(TEST_DIR)/gameUtil/listchooser/util/*.java \
	$(TEST_DIR)/map/*.java \
	$(TEST_DIR)/util/*.java \
	$(TEST_DIR)/action/*.java

# Règles
all: ares.jar demeter.jar

ares.jar: clean Ares
	jar cvfe ares.jar game.AresGame -C $(CLASSES_DIR) .

demeter.jar: clean Demeter
	jar cvfe demeter.jar game.DemeterGame -C $(CLASSES_DIR) .

Ares: $(SRC_FILES)
	$(JAVAC) -sourcepath $(SRC_DIR) $(SRC_DIR)/game/AresGame.java -d $(CLASSES_DIR)

Demeter: $(SRC_FILES)
	$(JAVAC) -sourcepath $(SRC_DIR) $(SRC_DIR)/game/DemeterMain.java -d $(CLASSES_DIR)

cls: $(SRC_FILES)
	$(JAVAC) -sourcepath $(SRC_DIR) $(SRC_FILES) -d $(CLASSES_DIR)

test: cls
	$(JAVAC) -classpath $(JUNIT):$(CLASSES_DIR) -sourcepath $(TEST_DIR) $(TEST_FILES) -d $(CLASSES_DIR)
	java -jar $(JUNIT) -classpath $(CLASSES_DIR) -scan-classpath

doc:
	javadoc -quiet -sourcepath $(SRC_DIR) \
		-subpackages gameUtil.cost gameUtil.biome gameUtil.building \
		gameUtil.item gameUtil.player gameUtil.listchooser gameUtil.objective \
		map util action -d docs

clean:
	rm -rf $(CLASSES_DIR)
