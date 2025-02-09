JAVAC = javac
SRC_DIR = src
CLASSES_DIR = classes

SRC_FILES = \
	src/gameUtil/building/Livrable2.java
	#src/action/*.java \
	#src/game/*.java \
	#src/gameUtil/biome/*.java \
	#src/gameUtil/building/*.java \
	#src/gameUtil/item/*.java \
	#src/gameUtil/player/*.java \
	#src/map/*.java \
	#src/util/*.java

CLASS_FILES = $(patsubst $(SRC_DIR)/%.java, $(CLASSES_DIR)/%.class, $(SRC_FILES))

all: $(CLASS_FILES)

$(CLASSES_DIR)/%.class: $(SRC_DIR)/%.java
	@mkdir -p $(dir $@)
	$(JAVAC) -d $(CLASSES_DIR) $<

clean:
	rm -rf $(CLASSES_DIR)

jar:
	make
	jar cvfe livrable2.jar gameUtil.building.Livrable2 -C classes .

doc:
	javadoc -quiet -sourcepath src -subpackages gameUtil.biome gameUtil.building gameUtil.item gameUtil.player map util -d docs
