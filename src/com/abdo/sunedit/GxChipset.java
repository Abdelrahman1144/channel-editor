package com.abdo.sunedit;
import java.util.List;
public class GxChipset implements Chipset {
 public String id(){return "gx";}public String title(){return "GX (جي إكس)";}
 public String subtitle(){return "تعديل أسماء محدود، لنسخة محددة";}
 public String example(){return "ست عينات نايل من الإصدارات المفحوصة. تغيير الاسم بنفس طوله، وحفظ جديد. باقي النسخ غير مدعومة.";}
 public boolean active(){return true;}public boolean detect(byte[]d){return Detect.prefix(d,"CDX\0");}
 public Object parse(byte[]d)throws Exception{return GxNames.parse(d);}
 public List<byte[]> channels(Object m,boolean r){return null;}public List<byte[]> transponders(Object m){return null;}public List<byte[]> satellites(Object m){return null;}
 public byte[] write(Object m){throw new UnsupportedOperationException("قراءة فقط");}
}
