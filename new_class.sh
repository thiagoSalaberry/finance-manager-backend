#!/bin/bash

for class_name in "$@"; do
    capital_class_name="$(tr '[:lower:]' '[:upper:]' <<< ${class_name:0:1})${class_name:1}"

    mkdir -p src/"$class_name"

    cat <<EOF > src/"$class_name"/"$capital_class_name".java
package $class_name;

public class $capital_class_name {

}
EOF

    echo "Clase $capital_class_name creada en src/$class_name/"
done
