package org.example;

import java.util.Arrays;
import java.util.HashMap;
import java.util.Map;
import java.util.stream.Stream;

public class UniqueLetterDecoder {

    public static String extractUniqueLetters(String input) {
        // Step 1: Count frequency of each character
        Map<Character, Integer> frequencyMap = new HashMap<>();
        for (char c : input.toCharArray()) {
            frequencyMap.put(c, frequencyMap.getOrDefault(c, 0) + 1);
        }

        // Step 2: Collect characters that appear only once
        StringBuilder result = new StringBuilder();
        for (char c : input.toCharArray()) {
            if (frequencyMap.get(c) == 1) {
                result.append(c);
            }
        }

        return result.toString();
    }

    public static void main(String[] args) {
        String encoded = "bakawjjpljgpdqfaqlqamfrbpmvxubgayzsvufdogbdrudgvuvuqxlwumlmvurlfjqjdvpvrdlvvqssyygqbmmjxbmzbxwsbjblxjrjvmbsdquxvldoldadpqlairbpfygmzuxylmydgqwrmwpbvwjjqdqopxqujzdfuwpdaqgylzvaymjowrqmrvdduwyoopfmgzoajuxplqqlbflxjxrvaaqqyvzfwgywawwqyvwrfdzwjvvyojawwlfqllavlzmlsrrsmqbgrgyxdryugxjrszwwglplsvvsfluxozyxatoqwubvjpwpymggrqmylaoawojxaarjlbrdozmygsjfavoldupwfgrlzcxsafrdmdszovasoxusoawlqoqfvodgbasxjpoqvmpdxjrsypzyvzllxlduluzlqbxmgwaxjyoxmvldjqpvgjguvzuaoqazqqfjgmozblbdpfoyrdfgrqzlzzjbuzjpldpypofmomvurprojfhbspawxrsszjjvosflzsjbjjodlppbqlbqbgdvdagaoqmpooxpumgzfgazoyxbwjzbolbswxpagpsolzmbdfmojajwovxyvpljjqrylbopgveufqlljmxrrxpqfjvuwfbamrvymquppszafydpwursjxwrpmwugzfufqvgygwpsqsoomlfudujxuvsbsfuplgslflaulzwoflwyypblwzqasfyzzqvglzzpypbqqporyzsrmzozlpbaqxwayppqdyszmvpfwlzjxfvymvfyzpzgrujxbravgfqoxbswbrqfolwyvpwyrdufzlbpzjyzxbbovmjjsodgzbgmsqpjvazapqfaxsxqylxmwbmuzujzbgjmqwlgudogsumyfbyqpzzmbgrpovqsoyyyjszuxodquyzbfxfbajppbgpgubqombjvywpawlmxfqluvrvpprjvuzjzsyfrmozsfpuydusayrqsnsuzuyfrqvfzyzygfdappzdd";
        var res = Stream.of(encoded.split(""));

        String decoded = extractUniqueLetters(encoded);
        System.out.println("Decoded message:");
        System.out.println(decoded);
    }
}
