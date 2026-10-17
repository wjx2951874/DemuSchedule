package org.yaml.snakeyaml.util;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import org.yaml.snakeyaml.nodes.MappingNode;
import org.yaml.snakeyaml.nodes.Node;
import org.yaml.snakeyaml.nodes.NodeTuple;
import org.yaml.snakeyaml.nodes.ScalarNode;
import org.yaml.snakeyaml.nodes.SequenceNode;
import org.yaml.snakeyaml.nodes.Tag;

/* loaded from: /home/user/Doubao/chats/38447649732000770/band9-schedule/var-analysis/apk/classes.dex */
public abstract class MergeUtils {
    private Tuple<List<NodeTuple>, Set<String>> filter(List<NodeTuple> list, Set<String> set) {
        int size = list.size();
        HashSet hashSet = new HashSet(size);
        ArrayList arrayList = new ArrayList(size);
        for (NodeTuple nodeTuple : list) {
            Node keyNode = nodeTuple.getKeyNode();
            if (keyNode instanceof ScalarNode) {
                String value = ((ScalarNode) keyNode).getValue();
                if (!set.contains(value)) {
                    arrayList.add(nodeTuple);
                    hashSet.add(value);
                }
            } else {
                arrayList.add(nodeTuple);
            }
        }
        return new Tuple<>(arrayList, hashSet);
    }

    public abstract MappingNode asMappingNode(Node node);

    public List<NodeTuple> flatten(MappingNode mappingNode) {
        List<NodeTuple> value = mappingNode.getValue();
        List<NodeTuple> list = value;
        boolean z3 = true;
        List<NodeTuple> list2 = value;
        while (z3) {
            ArrayList arrayList = new ArrayList(list.size());
            HashSet hashSet = new HashSet(list.size());
            ArrayList arrayList2 = new ArrayList(2);
            for (NodeTuple nodeTuple : list) {
                Node keyNode = nodeTuple.getKeyNode();
                if (keyNode.getTag().equals(Tag.MERGE)) {
                    arrayList2.add(nodeTuple);
                } else {
                    arrayList.add(nodeTuple);
                    if (keyNode instanceof ScalarNode) {
                        hashSet.add(((ScalarNode) keyNode).getValue());
                    }
                }
            }
            Iterator it = arrayList2.iterator();
            boolean z4 = false;
            while (it.hasNext()) {
                Node valueNode = ((NodeTuple) it.next()).getValueNode();
                if (valueNode instanceof SequenceNode) {
                    Iterator<Node> it2 = ((SequenceNode) valueNode).getValue().iterator();
                    while (it2.hasNext()) {
                        MappingNode asMappingNode = asMappingNode(it2.next());
                        z4 = z4 || asMappingNode.isMerged();
                        Tuple<List<NodeTuple>, Set<String>> filter = filter(asMappingNode.getValue(), hashSet);
                        arrayList.addAll(filter._1());
                        hashSet.addAll(filter._2());
                    }
                } else {
                    MappingNode asMappingNode2 = asMappingNode(valueNode);
                    z4 = z4 || asMappingNode2.isMerged();
                    Tuple<List<NodeTuple>, Set<String>> filter2 = filter(asMappingNode2.getValue(), hashSet);
                    arrayList.addAll(filter2._1());
                    hashSet.addAll(filter2._2());
                }
            }
            if (z4) {
                list = arrayList;
            }
            z3 = z4;
            list2 = arrayList;
        }
        return list2;
    }
}
