package solarxr_protocol.datatypes

import dev.slimevr.fbscodegen.runtime.FlatBufferReader
import dev.slimevr.fbscodegen.runtime.FlatBufferWriter
import dev.slimevr.fbscodegen.runtime.readFlatBufferString
import kotlin.Int
import kotlin.String
import kotlin.UByte
import kotlin.collections.List

/**
 * General purpose logging datatype
 */
public data class LogData(
  public val message: String? = null,
  public val `data`: List<UByte>? = null,
) {
  public fun encode(builder: FlatBufferWriter): Int {
    val __off_message = message?.let { builder.createString(it) }
    val __off_data = data?.let { builder.createByteVector(it.map { b -> b.toByte() }.toByteArray()) }

    builder.startTable(2)
    __off_message?.let { builder.addOffset(0, it, 0) }
    __off_data?.let { builder.addOffset(1, it, 0) }
    return builder.endTable()
  }

  public companion object {
    public fun decode(bb: FlatBufferReader, tableOffset: Int): LogData {
      val vtableOffset = tableOffset - bb.getInt(tableOffset)
      val vtableSize = bb.getShort(vtableOffset).toInt()

      val __offset_message = if (vtableSize > 4) bb.getShort(vtableOffset + 4).toInt() else 0
      val __offset_data = if (vtableSize > 6) bb.getShort(vtableOffset + 6).toInt() else 0

      return LogData(
              message = if (__offset_message != 0) readFlatBufferString(bb, tableOffset + __offset_message) else null,
              data = if (__offset_data != 0) { val vecOff = tableOffset + __offset_data + bb.getInt(tableOffset + __offset_data); val len = bb.getInt(vecOff); (0 until len).mapNotNull { i -> bb.get(vecOff + 4 + i * 1).toUByte() } } else null
          )
    }
  }
}

/**
 * A list of error codes for error conditions on the device
 */
public enum class FirmwareErrorCode(
  public val `value`: UByte,
) {
  OTHER(0.toUByte()),
  DISCONNECTED(1.toUByte()),
  OCCLUDED(2.toUByte()),
  IMU_ERROR(3.toUByte()),
  ;

  public companion object {
    public fun fromValue(`value`: UByte): FirmwareErrorCode? = entries.firstOrNull { it.value == value }
  }
}

public enum class TrackerActionMethod(
  public val `value`: UByte,
) {
  TAP(0.toUByte()),
  BUTTON(1.toUByte()),
  BOTH(2.toUByte()),
  ;

  public companion object {
    public fun fromValue(`value`: UByte): TrackerActionMethod? = entries.firstOrNull { it.value == value }
  }
}

/**
 * Different parts of the body. Maps to each possible bone in the skeleton.
 * These are *NOT* the trackers.
 */
public enum class BodyPart(
  public val `value`: UByte,
) {
  NONE(0.toUByte()),
  HEAD(1.toUByte()),
  NECK(2.toUByte()),
  UPPER_CHEST(3.toUByte()),
  LOWER_CHEST(4.toUByte()),
  UPPER_WAIST(5.toUByte()),
  LOWER_WAIST(6.toUByte()),
  HIP(7.toUByte()),
  LEFT_UPPER_LEG(8.toUByte()),
  RIGHT_UPPER_LEG(9.toUByte()),
  LEFT_LOWER_LEG(10.toUByte()),
  RIGHT_LOWER_LEG(11.toUByte()),
  LEFT_FOOT(12.toUByte()),
  RIGHT_FOOT(13.toUByte()),
  LEFT_UPPER_ARM(14.toUByte()),
  RIGHT_UPPER_ARM(15.toUByte()),
  LEFT_LOWER_ARM(16.toUByte()),
  RIGHT_LOWER_ARM(17.toUByte()),
  LEFT_HAND(18.toUByte()),
  RIGHT_HAND(19.toUByte()),
  LEFT_SHOULDER(20.toUByte()),
  RIGHT_SHOULDER(21.toUByte()),
  LEFT_THUMB_METACARPAL(22.toUByte()),
  LEFT_THUMB_PROXIMAL(23.toUByte()),
  LEFT_THUMB_DISTAL(24.toUByte()),
  LEFT_INDEX_PROXIMAL(25.toUByte()),
  LEFT_INDEX_INTERMEDIATE(26.toUByte()),
  LEFT_INDEX_DISTAL(27.toUByte()),
  LEFT_MIDDLE_PROXIMAL(28.toUByte()),
  LEFT_MIDDLE_INTERMEDIATE(29.toUByte()),
  LEFT_MIDDLE_DISTAL(30.toUByte()),
  LEFT_RING_PROXIMAL(31.toUByte()),
  LEFT_RING_INTERMEDIATE(32.toUByte()),
  LEFT_RING_DISTAL(33.toUByte()),
  LEFT_LITTLE_PROXIMAL(34.toUByte()),
  LEFT_LITTLE_INTERMEDIATE(35.toUByte()),
  LEFT_LITTLE_DISTAL(36.toUByte()),
  RIGHT_THUMB_METACARPAL(37.toUByte()),
  RIGHT_THUMB_PROXIMAL(38.toUByte()),
  RIGHT_THUMB_DISTAL(39.toUByte()),
  RIGHT_INDEX_PROXIMAL(40.toUByte()),
  RIGHT_INDEX_INTERMEDIATE(41.toUByte()),
  RIGHT_INDEX_DISTAL(42.toUByte()),
  RIGHT_MIDDLE_PROXIMAL(43.toUByte()),
  RIGHT_MIDDLE_INTERMEDIATE(44.toUByte()),
  RIGHT_MIDDLE_DISTAL(45.toUByte()),
  RIGHT_RING_PROXIMAL(46.toUByte()),
  RIGHT_RING_INTERMEDIATE(47.toUByte()),
  RIGHT_RING_DISTAL(48.toUByte()),
  RIGHT_LITTLE_PROXIMAL(49.toUByte()),
  RIGHT_LITTLE_INTERMEDIATE(50.toUByte()),
  RIGHT_LITTLE_DISTAL(51.toUByte()),
  LEFT_BIG_TOE(52.toUByte()),
  LEFT_INDEX_TOE(53.toUByte()),
  LEFT_MIDDLE_TOE(54.toUByte()),
  LEFT_RING_TOE(55.toUByte()),
  LEFT_LITTLE_TOE(56.toUByte()),
  RIGHT_BIG_TOE(57.toUByte()),
  RIGHT_INDEX_TOE(58.toUByte()),
  RIGHT_MIDDLE_TOE(59.toUByte()),
  RIGHT_RING_TOE(60.toUByte()),
  RIGHT_LITTLE_TOE(61.toUByte()),
  LEFT_BUST(62.toUByte()),
  RIGHT_BUST(63.toUByte()),
  LEFT_POSTERIOR(64.toUByte()),
  RIGHT_POSTERIOR(65.toUByte()),
  TAIL(66.toUByte()),
  TAIL_1(67.toUByte()),
  TAIL_2(68.toUByte()),
  TAIL_3(69.toUByte()),
  TAIL_4(70.toUByte()),
  TAIL_5(71.toUByte()),
  TAIL_6(72.toUByte()),
  HAIR_CENTER_1(73.toUByte()),
  HAIR_CENTER_2(74.toUByte()),
  HAIR_CENTER_3(75.toUByte()),
  HAIR_CENTER_4(76.toUByte()),
  HAIR_CENTER_5(77.toUByte()),
  HAIR_CENTER_6(78.toUByte()),
  HAIR_LEFT_1(79.toUByte()),
  HAIR_LEFT_2(80.toUByte()),
  HAIR_LEFT_3(81.toUByte()),
  HAIR_LEFT_4(82.toUByte()),
  HAIR_LEFT_5(83.toUByte()),
  HAIR_LEFT_6(84.toUByte()),
  HAIR_RIGHT_1(85.toUByte()),
  HAIR_RIGHT_2(86.toUByte()),
  HAIR_RIGHT_3(87.toUByte()),
  HAIR_RIGHT_4(88.toUByte()),
  HAIR_RIGHT_5(89.toUByte()),
  HAIR_RIGHT_6(90.toUByte()),
  ;

  public companion object {
    public fun fromValue(`value`: UByte): BodyPart? = entries.firstOrNull { it.value == value }
  }
}

public enum class TrackerStatus(
  public val `value`: UByte,
) {
  NONE(0.toUByte()),
  DISCONNECTED(1.toUByte()),
  OK(2.toUByte()),
  BUSY(3.toUByte()),
  ERROR(4.toUByte()),
  OCCLUDED(5.toUByte()),
  TIMED_OUT(6.toUByte()),
  SLEEPING(7.toUByte()),
  /**
   * Connected but not used until its firmware is updated
   */
  UPDATE_REQUIRED(8.toUByte()),
  ;

  public companion object {
    public fun fromValue(`value`: UByte): TrackerStatus? = entries.firstOrNull { it.value == value }
  }
}

public enum class MagnetometerStatus(
  public val `value`: UByte,
) {
  NOT_SUPPORTED(0.toUByte()),
  DISABLED(1.toUByte()),
  ENABLED(2.toUByte()),
  ;

  public companion object {
    public fun fromValue(`value`: UByte): MagnetometerStatus? = entries.firstOrNull { it.value == value }
  }
}

public enum class MountingMethod(
  public val `value`: UByte,
) {
  UNKNOWN(0.toUByte()),
  MANUAL(1.toUByte()),
  POSE(2.toUByte()),
  STEP(3.toUByte()),
  ;

  public companion object {
    public fun fromValue(`value`: UByte): MountingMethod? = entries.firstOrNull { it.value == value }
  }
}

public enum class DeviceOrigin(
  public val `value`: UByte,
) {
  NONE(0.toUByte()),
  DRIVER(1.toUByte()),
  UDP(2.toUByte()),
  HID(3.toUByte()),
  VRC(4.toUByte()),
  VMC(5.toUByte()),
  ;

  public companion object {
    public fun fromValue(`value`: UByte): DeviceOrigin? = entries.firstOrNull { it.value == value }
  }
}
