package org.yaml.snakeyaml.scanner;

import org.yaml.snakeyaml.tokens.Token;

/* loaded from: /home/user/Doubao/chats/38447649732000770/band9-schedule/var-analysis/apk/classes.dex */
public interface Scanner {
    boolean checkToken(Token.ID id);

    boolean checkToken(Token.ID... idArr);

    Token getToken();

    Token peekToken();

    void resetDocumentIndex();
}
