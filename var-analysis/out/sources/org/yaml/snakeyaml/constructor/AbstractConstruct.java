package org.yaml.snakeyaml.constructor;

import org.yaml.snakeyaml.error.YAMLException;
import org.yaml.snakeyaml.nodes.Node;

/* loaded from: /home/user/Doubao/chats/38447649732000770/band9-schedule/var-analysis/apk/classes.dex */
public abstract class AbstractConstruct implements Construct {
    @Override // org.yaml.snakeyaml.constructor.Construct
    public void construct2ndStep(Node node, Object obj) {
        if (node.isTwoStepsConstruction()) {
            throw new IllegalStateException("Not Implemented in ".concat(getClass().getName()));
        }
        throw new YAMLException("Unexpected recursive structure for Node: " + node);
    }
}
