package uk.gov.hscic.uuidtestharness;

import org.ihtsdo.conversion.utils.CommonUtils;
import org.ihtsdo.otf.mapping.services.helpers.ConfigUtility;
import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertNotEquals;
import org.junit.Test;

public class UuidTest {

  public UuidTest() {
  }

  @Test
  public void testOriginalLineGuids() throws Exception {

    System.out.println("-- testOriginalLineGuids --\n");

    //0   1             2       3         4         5                     6         7           8       9         10        11            12
    //id	effectiveTime	active	moduleId	refsetId	referencedComponentId	mapGroup	mapPriority	mapRule	mapAdvice	mapTarget	correlationId	mapBlock
    String[] originalDataLines = {
      // Q208 targets
      "007a93da-c018-5726-a9a7-9e9e857d476c	20141001	1	999000031000000106	999001921000000102	205872007	1	1			Q208	447561005	1",
      "01eddce0-986a-56f7-9098-26f41da15f86	20141001	1	999000031000000106	999001921000000102	204408007	1	1			Q208	447561005	1",
      "04782908-5da1-5a6d-8d44-5a17eb45adc6	20141001	1	999000031000000106	999001921000000102	516971000000108	1	1			Q208	447561005	1",
      "07682e44-5788-579c-a6fd-7253f66ebed9	20141001	1	999000031000000106	999001921000000102	438871000000100	1	1			Q208	447561005	1",
      "0985edd9-ea73-52c6-b964-1e90331b9c1f	20141001	1	999000031000000106	999001921000000102	726631000000109	1	1			Q208	447561005	1",
      "0a0edce6-9058-5972-849a-58e6d65caddc	20141001	1	999000031000000106	999001921000000102	13213009	1	26			Q208	447561005	1",
      "0b4b0baf-3749-5ac3-a27b-de0d011c58f0	20141001	1	999000031000000106	999001921000000102	728831000000109	1	2			Q208	447561005	1",
      "10484df5-1be4-5ab4-8a59-5f1b086c672f	20141001	1	999000031000000106	999001921000000102	448681000	1	1			Q208	447561005	1",
      // A target
      "00000101-577c-5a09-be28-2c43e980c067	20141001	1	999000031000000106	999001921000000102	57054005	2	1			I520A	447561005	2",
      // D target
      "ff2368ca-d127-5977-9e75-e75311edcb46	20141001	1	999000031000000106	999001921000000102	193179000	1	1			M300D	447561005	1",
      // X target
      "ff0887ab-0cde-5e30-b6c8-e70f4ff776cb	20141001	1	999000031000000106	999001921000000102	872451000000100	2	1			L97X	447561005	1",
      // XA target
      "00b89afb-c551-5851-b827-b06e27d4e516	20141001	1	999000031000000106	999001921000000102	9859006	2	1			L82XA	447561005	1",
      // XD target
      "012cd358-b68f-5cb6-8aff-9f8539b99c95	20141001	1	999000031000000106	999001921000000102	201731007	1	9			D71XD	447561005	1",
      // # targets
      "00000291-da7e-58b2-a951-999291729fd5	20150401	1	999000031000000106	999001921000000102	27250411000001105	1	1		Not in scope of the classification	#NIS	447561005	1",
      "001ac905-d0ed-5f52-b19c-654a025b3deb	20141001	1	999000031000000106	999001921000000102	85530002	1	1		Not classifiable	#NC	447561005	1",
      "0028ee1f-643f-5024-ba68-58a879bde7ae	20141001	1	999000031000000106	999001921000000102	128058007	1	1		High level concept	#HLT	447561005	1"
    };

    for (String line : originalDataLines) {

      String[] fields = line.split("\t");

      String dataUuid = fields[0];

      String refSetId = fields[4];
      String referencedComponentId = fields[5];
      int mapGroup = Integer.valueOf(fields[6]);
      String mapRule = fields[8];
      String mapTarget = fields[10];
      int mapBlock = Integer.valueOf(fields[12]);

      String rf1rf2Data = refSetId
              + referencedComponentId
              + mapBlock
              + mapGroup
              + mapTarget;

      String xmapData = refSetId
              + referencedComponentId
              + mapGroup
              + mapRule
              + mapTarget;

      String rf1rf2_rf1rf2 = CommonUtils.get(null, rf1rf2Data).toString();
      String xmap_xmap = ConfigUtility.getUuidForString(xmapData).toString();
      String xmap_rf1rf2 = ConfigUtility.getUuidForString(rf1rf2Data).toString();

      System.out.println("\t-- rf1-rf2-converter UUID function + rf1-rf2-converter data --");
      System.out.println("\t" + dataUuid + " == " + rf1rf2_rf1rf2 + " : " + dataUuid.equals(rf1rf2_rf1rf2));
      System.out.println("\t-- xmap UUID function + xmap data --");
      System.out.println("\t" + dataUuid + " == " + xmap_xmap + " : " + dataUuid.equals(xmap_xmap));
      System.out.println("\t-- xmap UUID function + rf1-rf2-converter data --");
      System.out.println("\t" + dataUuid + " == " + xmap_rf1rf2 + " : " + dataUuid.equals(xmap_rf1rf2));
      System.out.println("\n");

      assertEquals(dataUuid, rf1rf2_rf1rf2);
      assertNotEquals(dataUuid, xmap_xmap);
      assertNotEquals(dataUuid, xmap_rf1rf2);
    }
  }

  @Test
  public void testStandardisedLineGuids() throws Exception {

    System.out.println("-- testStandardisedLineGuids --\n");

    //0   1             2       3         4         5                     6         7           8       9         10        11            12
    //id	effectiveTime	active	moduleId	refsetId	referencedComponentId	mapGroup	mapPriority	mapRule	mapAdvice	mapTarget	correlationId	mapBlock
    String[] standardisedDataLines = {
      // Q208 targets
      "007a93da-c018-5726-a9a7-9e9e857d476c	20141001	1	999000031000000106	999001921000000102	205872007	1	1			Q20.8	447561005	1",
      "01eddce0-986a-56f7-9098-26f41da15f86	20141001	1	999000031000000106	999001921000000102	204408007	1	1			Q20.8	447561005	1",
      "04782908-5da1-5a6d-8d44-5a17eb45adc6	20141001	1	999000031000000106	999001921000000102	516971000000108	1	1			Q20.8	447561005	1",
      "07682e44-5788-579c-a6fd-7253f66ebed9	20141001	1	999000031000000106	999001921000000102	438871000000100	1	1			Q20.8	447561005	1",
      "0985edd9-ea73-52c6-b964-1e90331b9c1f	20141001	1	999000031000000106	999001921000000102	726631000000109	1	1			Q20.8	447561005	1",
      "0a0edce6-9058-5972-849a-58e6d65caddc	20141001	1	999000031000000106	999001921000000102	13213009	1	26			Q20.8	447561005	1",
      "0b4b0baf-3749-5ac3-a27b-de0d011c58f0	20141001	1	999000031000000106	999001921000000102	728831000000109	1	2			Q20.8	447561005	1",
      "10484df5-1be4-5ab4-8a59-5f1b086c672f	20141001	1	999000031000000106	999001921000000102	448681000	1	1			Q20.8	447561005	1",
      // A target
      "00000101-577c-5a09-be28-2c43e980c067	20141001	1	999000031000000106	999001921000000102	57054005	2	1			I52.0	447561005	2",
      // D target
      "ff2368ca-d127-5977-9e75-e75311edcb46	20141001	1	999000031000000106	999001921000000102	193179000	1	1			M30.0	447561005	1",
      // X target
      "ff0887ab-0cde-5e30-b6c8-e70f4ff776cb	20141001	1	999000031000000106	999001921000000102	872451000000100	2	1			L97.X	447561005	1",
      // XA target
      "00b89afb-c551-5851-b827-b06e27d4e516	20141001	1	999000031000000106	999001921000000102	9859006	2	1			L82.X	447561005	1",
      // XD target
      "012cd358-b68f-5cb6-8aff-9f8539b99c95	20141001	1	999000031000000106	999001921000000102	201731007	1	9			D71.X	447561005	1",
      // # targets
      "00000291-da7e-58b2-a951-999291729fd5	20150401	1	999000031000000106	999001921000000102	27250411000001105	1	1		Not in scope of the classification	#NIS	447561005	1",
      "001ac905-d0ed-5f52-b19c-654a025b3deb	20141001	1	999000031000000106	999001921000000102	85530002	1	1		Not classifiable	#NC	447561005	1",
      "0028ee1f-643f-5024-ba68-58a879bde7ae	20141001	1	999000031000000106	999001921000000102	128058007	1	1		High level concept	#HLT	447561005	1"
    };

    for (String line : standardisedDataLines) {

      String[] fields = line.split("\t");

      String dataUuid = fields[0];

      String refSetId = fields[4];
      String referencedComponentId = fields[5];
      int mapGroup = Integer.valueOf(fields[6]);
      String mapRule = fields[8];
      String mapTarget = fields[10];
      int mapBlock = Integer.valueOf(fields[12]);

      String rf1rf2Data = refSetId
              + referencedComponentId
              + mapBlock
              + mapGroup
              + mapTarget;

      String xmapData = refSetId
              + referencedComponentId
              + mapGroup
              + mapRule
              + mapTarget;

      String rf1rf2_rf1rf2 = CommonUtils.get(null, rf1rf2Data).toString();
      String xmap_xmap = ConfigUtility.getUuidForString(xmapData).toString();
      String xmap_rf1rf2 = ConfigUtility.getUuidForString(rf1rf2Data).toString();

      System.out.println("\t-- rf1-rf2-converter UUID function + rf1-rf2-converter data --");
      System.out.println("\t" + dataUuid + " == " + rf1rf2_rf1rf2 + " : " + dataUuid.equals(rf1rf2_rf1rf2));
      System.out.println("\t-- xmap UUID function + xmap data --");
      System.out.println("\t" + dataUuid + " == " + xmap_xmap + " : " + dataUuid.equals(xmap_xmap));
      System.out.println("\t-- xmap UUID function + rf1-rf2-converter data --");
      System.out.println("\t" + dataUuid + " == " + xmap_rf1rf2 + " : " + dataUuid.equals(xmap_rf1rf2));
      System.out.println("\n");
    }
  }

  @Test
  public void testOriginalI520AGuids() throws Exception {

    System.out.println("-- testOriginalI520AGuids --\n");

    //0   1             2       3         4         5                     6         7           8       9         10        11            12
    //id	effectiveTime	active	moduleId	refsetId	referencedComponentId	mapGroup	mapPriority	mapRule	mapAdvice	mapTarget	correlationId	mapBlock
    String[] originalI520ALines = {
      "00000101-577c-5a09-be28-2c43e980c067	20141001	1	999000031000000106	999001921000000102	57054005	2	1			I520A	447561005	2",
      "042cdef6-e24d-5200-b671-e4fdfc5934d8	20151001	1	999000031000000106	999001921000000102	1084791000119106	1	1			I520A	447561005	2",
      "054cc4f0-ce6d-5d1c-8a67-c9ad15b3b25f	20141001	1	999000031000000106	999001921000000102	56265001	1	2		Additional code mandatory for I520A	I520A	447561005	1",
      "0af689e1-e1ff-5c40-9940-a2d139de5f66	20141001	1	999000031000000106	999001921000000102	371068009	1	1			I520A	447561005	3",
      "0ebd745b-a2cb-5bd1-8384-b2b6ced546d8	20141001	1	999000031000000106	999001921000000102	57054005	1	1			I520A	447561005	3",
      "0ec4b704-3493-5437-8b5e-256b58f54cd3	20141001	1	999000031000000106	999001921000000102	62827000	2	1			I520A	447561005	2",
      "120844ca-7057-565d-9288-f4b3dbe5c316	20141001	1	999000031000000106	999001921000000102	418044006	1	1			I520A	447561005	2",
      "2056fe9a-92f5-513b-ae14-26a1ecc40f7d	20141001	1	999000031000000106	999001921000000102	33618002	2	1			I520A	447561005	1",
      "2ba0f342-dc8a-50ae-9051-008d2617d370	20141001	1	999000031000000106	999001921000000102	195589006	1	1		Additional code mandatory for I520A	I520A	447561005	1",
      "3405741e-cf12-5058-862d-751c62fc22b2	20141001	1	999000031000000106	999001921000000102	373139003	1	1			I520A	447561005	3",
      "39d5ab44-b2b2-5ffa-8c87-4ba86c222624	20141001	1	999000031000000106	999001921000000102	9241004	1	1			I520A	447561005	2",
      "3e6cf22f-f045-5629-b99c-7a9ffc4405f8	20141001	1	999000031000000106	999001921000000102	570811000000104	2	1			I520A	447561005	1",
      "43251d69-ed66-5ca1-a48d-d0f391193749	20141001	1	999000031000000106	999001921000000102	418044006	2	1			I520A	447561005	3",
      "5969d390-f340-5db5-9b9f-2ff3746f765f	20151001	1	999000031000000106	999001921000000102	1084791000119106	2	1			I520A	447561005	1",
      "59d55aa7-fc0f-518c-af83-662b777c312e	20141001	1	999000031000000106	999001921000000102	371068009	2	1			I520A	447561005	2",
      "5fea286a-8b12-58a7-99c5-cfbc9f17df2a	20141001	1	999000031000000106	999001921000000102	373139003	2	1			I520A	447561005	2",
      "6039ea83-eaaf-530d-b480-0f754afb1ed8	20141001	1	999000031000000106	999001921000000102	62827000	1	1			I520A	447561005	3",
      "671632cf-f91b-539f-9156-d53f4038059f	20141001	1	999000031000000106	999001921000000102	398274000	2	1			I520A	447561005	2",
      "7267a5ff-1d41-593a-9231-a90def1c0f2e	20141001	1	999000031000000106	999001921000000102	570801000000101	2	1			I520A	447561005	1",
      "74117b02-8997-5610-b405-edb5cddd1132	20141001	1	999000031000000106	999001921000000102	398274000	1	1			I520A	447561005	3",
      "761c6ec8-c389-51f7-aa51-68f7bfcf4d98	20141001	1	999000031000000106	999001921000000102	405548009	2	1			I520A	447561005	2",
      "8143a3f1-9e1e-5e95-a338-bdf210c4f68e	20141001	1	999000031000000106	999001921000000102	9241004	2	1			I520A	447561005	1",
      "880c3aca-911f-5ac1-a9f2-49ed4df09d6a	20141001	1	999000031000000106	999001921000000102	186371004	2	1			I520A	447561005	1",
      "912474bb-f322-53de-b245-cfccb4701436	20141001	1	999000031000000106	999001921000000102	186367002	1	1			I520A	447561005	2",
      "93a6f35e-4645-5a54-a3fd-66f13505da5f	20141001	1	999000031000000106	999001921000000102	570811000000104	1	1			I520A	447561005	2",
      "a308d9a7-ecf5-535d-b5e2-32151c105d57	20141001	1	999000031000000106	999001921000000102	66514008	1	1			I520A	447561005	3",
      "a51a26f1-8259-5da8-a9ca-2c79c0097da8	20141001	1	999000031000000106	999001921000000102	425548001	2	1			I520A	447561005	2",
      "b2d19ebb-00ad-5dc3-aaca-ffd675053781	20141001	1	999000031000000106	999001921000000102	405548009	1	1			I520A	447561005	5",
      "b6ed9b81-4d72-5156-bb59-6fb13402e2ae	20141001	1	999000031000000106	999001921000000102	186371004	1	1			I520A	447561005	2",
      "c79e3cba-1c22-54db-a004-f11fcc7bfe9f	20141001	1	999000031000000106	999001921000000102	70390005	1	1			I520A	447561005	3",
      "c808e3b3-e63d-5bfb-8767-918eb0b31173	20141001	1	999000031000000106	999001921000000102	186367002	2	1			I520A	447561005	1",
      "c9bd8324-0db0-5f02-a9f8-482b50c05ba6	20141001	1	999000031000000106	999001921000000102	77863005	2	1			I520A	447561005	1",
      "cfbd09f2-2b9d-5aac-ae44-3be40ad7aa52	20141001	1	999000031000000106	999001921000000102	425548001	1	1			I520A	447561005	5",
      "da5c51ba-f7a4-5bdb-8bbc-f1b4c100400f	20141001	1	999000031000000106	999001921000000102	33618002	1	1			I520A	447561005	2",
      "df574b41-f052-58d5-8743-47f6a6f6117e	20141001	1	999000031000000106	999001921000000102	399451000000103	1	1		Additional code mandatory for I520A	I520A	447561005	1",
      "e51375f5-f1fa-5d80-84ee-9ee6fa7067c4	20141001	1	999000031000000106	999001921000000102	66514008	2	1			I520A	447561005	2",
      "eff1d03d-e05d-51b5-9493-b393924db2d9	20141001	1	999000031000000106	999001921000000102	570801000000101	1	1			I520A	447561005	2",
      "fc81447a-72bb-5667-9417-960cfc112d1e	20141001	1	999000031000000106	999001921000000102	77863005	1	1			I520A	447561005	2",
      "fe045887-978b-5dcf-bf6b-3bdfeb0047c4	20141001	1	999000031000000106	999001921000000102	70390005	2	1			I520A	447561005	2"
    };

    for (String line : originalI520ALines) {

      String[] fields = line.split("\t");

      String dataUuid = fields[0];

      String refSetId = fields[4];
      String referencedComponentId = fields[5];
      int mapGroup = Integer.valueOf(fields[6]);
      String mapRule = fields[8];
      String mapTarget = fields[10];
      int mapBlock = Integer.valueOf(fields[12]);

      String rf1rf2Data = refSetId
              + referencedComponentId
              + mapBlock
              + mapGroup
              + mapTarget;

      String xmapData = refSetId
              + referencedComponentId
              + mapGroup
              + mapRule
              + mapTarget;

      String rf1rf2_rf1rf2 = CommonUtils.get(null, rf1rf2Data).toString();
      String xmap_xmap = ConfigUtility.getUuidForString(xmapData).toString();
      String xmap_rf1rf2 = ConfigUtility.getUuidForString(rf1rf2Data).toString();

      System.out.println("\t-- rf1-rf2-converter UUID function + rf1-rf2-converter data --");
      System.out.println("\t" + dataUuid + " == " + rf1rf2_rf1rf2 + " : " + dataUuid.equals(rf1rf2_rf1rf2));
      System.out.println("\t-- xmap UUID function + xmap data --");
      System.out.println("\t" + dataUuid + " == " + xmap_xmap + " : " + dataUuid.equals(xmap_xmap));
      System.out.println("\t-- xmap UUID function + rf1-rf2-converter data --");
      System.out.println("\t" + dataUuid + " == " + xmap_rf1rf2 + " : " + dataUuid.equals(xmap_rf1rf2));
      System.out.println("\n");

      assertEquals(dataUuid, rf1rf2_rf1rf2);
      assertNotEquals(dataUuid, xmap_xmap);
      assertNotEquals(dataUuid, xmap_rf1rf2);
    }
  }
}
