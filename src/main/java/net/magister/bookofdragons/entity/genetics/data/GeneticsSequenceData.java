package net.magister.bookofdragons.entity.genetics.data;

import java.util.Base64;

public final class GeneticsSequenceData {
    private static final String A = "Pd1zC3nrfsAn75s2PAPsG2IFdd8e9acS0ep6cgzT0rg=";

    public static byte[] seed() {
        return Base64.getDecoder().decode(A);
    }
}