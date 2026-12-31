package com.aurawalls.app;
import android.content.Context;
import java.security.*;
import java.security.spec.X509EncodedKeySpec;
import java.util.*;
public final class License {
 static final String PUBLIC_KEY="MIIBIjANBgkqhkiG9w0BAQEFAAOCAQ8AMIIBCgKCAQEApM/iRz5LKSpUfzXy5TaYlohnAy8d8BXdK0jLuF4p4dsm7apZaFu8q0I4Mm7X/b9dEmXCKm8uSKG0R4ijUQU7dDuhi/NbVH/ZSNKnRgG/Y7IZyR/SL8qqLED7LsBL3mIRrT/vteeEEkq2WLWM8CHkwiWlOdH57A5ccN78kGb3omeBOQ243NuN5zC2FoOfAYcVnWJsNHAnuQ+8fBNmPDMFYVEuxE++jot3dkqfgKKNT3j0HA7pNoTjWEhWtxjtc5K1WcjfkMkT2i+UE79e9DQbf8iQJ7sIInHlEoMzRrhzVUEHawGxHXbN5Q4J8v4XMj61mBqKKcGNY/xB2ZzG4T2cmQIDAQAB";
 static String device(Context c){android.content.SharedPreferences p=c.getSharedPreferences("license",0);String id=p.getString("device",null);if(id==null){id="AW-"+UUID.randomUUID().toString().substring(0,8).toUpperCase(Locale.ROOT)+"-"+UUID.randomUUID().toString().substring(0,8).toUpperCase(Locale.ROOT);p.edit().putString("device",id).apply();}return id;}
 static boolean verify(Context c,String code){try{String[] parts=code.trim().split("\.");if(parts.length!=2)return false;String payload=new String(Base64.getUrlDecoder().decode(parts[0]),java.nio.charset.StandardCharsets.UTF_8);if(!payload.equals("AURAWALLS|"+device(c)+"|PREMIUM"))return false;PublicKey key=KeyFactory.getInstance("RSA").generatePublic(new X509EncodedKeySpec(Base64.getDecoder().decode(PUBLIC_KEY)));Signature s=Signature.getInstance("SHA256withRSA");s.initVerify(key);s.update(payload.getBytes(java.nio.charset.StandardCharsets.UTF_8));return s.verify(Base64.getUrlDecoder().decode(parts[1]));}catch(Exception e){return false;}}
 static boolean premium(Context c){return verify(c,c.getSharedPreferences("license",0).getString("code",""));}
 static boolean activate(Context c,String code){if(!verify(c,code))return false;c.getSharedPreferences("license",0).edit().putString("code",code.trim()).apply();return true;}
}
