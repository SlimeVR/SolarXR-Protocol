package solarxr_protocol.rpc

import dev.slimevr.fbscodegen.runtime.FlatBufferReader
import dev.slimevr.fbscodegen.runtime.FlatBufferWriter
import kotlin.Boolean
import kotlin.Float
import kotlin.Int
import kotlin.UByte

public class DriverSettingsRequest : RpcMessage {
  public fun encode(builder: FlatBufferWriter): Int {
    builder.startTable(0)
    return builder.endTable()
  }

  public companion object {
    public fun decode(bb: FlatBufferReader, tableOffset: Int): DriverSettingsRequest = DriverSettingsRequest()
  }
}

public data class DriverSettingsResponse(
  public val enabled: Boolean = false,
  public val sendVelocity: Boolean = false,
  public val controllerTrackingFallback: Boolean = false,
  public val controllerTrackingFallbackPoseDeadzone: Float = 0.0f,
  public val controllerTrackingFallbackInterpolation: Boolean = false,
  public val controllerTrackingFallbackInterpolationDuration: Float = 0.0f,
) : RpcMessage {
  public fun encode(builder: FlatBufferWriter): Int {

    builder.startTable(6)
    builder.addBoolean(0, enabled, false)
    builder.addBoolean(1, sendVelocity, false)
    builder.addBoolean(2, controllerTrackingFallback, false)
    builder.addFloat(3, controllerTrackingFallbackPoseDeadzone, 0.0)
    builder.addBoolean(4, controllerTrackingFallbackInterpolation, false)
    builder.addFloat(5, controllerTrackingFallbackInterpolationDuration, 0.0)
    return builder.endTable()
  }

  public companion object {
    public fun decode(bb: FlatBufferReader, tableOffset: Int): DriverSettingsResponse {
      val vtableOffset = tableOffset - bb.getInt(tableOffset)
      val vtableSize = bb.getShort(vtableOffset).toInt()

      val __offset_enabled = if (vtableSize > 4) bb.getShort(vtableOffset + 4).toInt() else 0
      val __offset_sendVelocity = if (vtableSize > 6) bb.getShort(vtableOffset + 6).toInt() else 0
      val __offset_controllerTrackingFallback = if (vtableSize > 8) bb.getShort(vtableOffset + 8).toInt() else 0
      val __offset_controllerTrackingFallbackPoseDeadzone = if (vtableSize > 10) bb.getShort(vtableOffset + 10).toInt() else 0
      val __offset_controllerTrackingFallbackInterpolation = if (vtableSize > 12) bb.getShort(vtableOffset + 12).toInt() else 0
      val __offset_controllerTrackingFallbackInterpolationDuration = if (vtableSize > 14) bb.getShort(vtableOffset + 14).toInt() else 0

      return DriverSettingsResponse(
              enabled = if (__offset_enabled != 0) bb.get(tableOffset + __offset_enabled) != 0.toByte() else false,
              sendVelocity = if (__offset_sendVelocity != 0) bb.get(tableOffset + __offset_sendVelocity) != 0.toByte() else false,
              controllerTrackingFallback = if (__offset_controllerTrackingFallback != 0) bb.get(tableOffset + __offset_controllerTrackingFallback) != 0.toByte() else false,
              controllerTrackingFallbackPoseDeadzone = if (__offset_controllerTrackingFallbackPoseDeadzone != 0) bb.getFloat(tableOffset + __offset_controllerTrackingFallbackPoseDeadzone) else 0.0f,
              controllerTrackingFallbackInterpolation = if (__offset_controllerTrackingFallbackInterpolation != 0) bb.get(tableOffset + __offset_controllerTrackingFallbackInterpolation) != 0.toByte() else false,
              controllerTrackingFallbackInterpolationDuration = if (__offset_controllerTrackingFallbackInterpolationDuration != 0) bb.getFloat(tableOffset + __offset_controllerTrackingFallbackInterpolationDuration) else 0.0f
          )
    }
  }
}

/**
 * See member descriptions in DriverSettingsResponse.
 */
public data class ChangeDriverSettingsRequest(
  public val enabled: Boolean = false,
  public val sendVelocity: Boolean = false,
  public val controllerTrackingFallback: Boolean = false,
  public val controllerTrackingFallbackPoseDeadzone: Float = 0.0f,
  public val controllerTrackingFallbackInterpolation: Boolean = false,
  public val controllerTrackingFallbackInterpolationDuration: Float = 0.0f,
) : RpcMessage {
  public fun encode(builder: FlatBufferWriter): Int {

    builder.startTable(6)
    builder.addBoolean(0, enabled, false)
    builder.addBoolean(1, sendVelocity, false)
    builder.addBoolean(2, controllerTrackingFallback, false)
    builder.addFloat(3, controllerTrackingFallbackPoseDeadzone, 0.0)
    builder.addBoolean(4, controllerTrackingFallbackInterpolation, false)
    builder.addFloat(5, controllerTrackingFallbackInterpolationDuration, 0.0)
    return builder.endTable()
  }

  public companion object {
    public fun decode(bb: FlatBufferReader, tableOffset: Int): ChangeDriverSettingsRequest {
      val vtableOffset = tableOffset - bb.getInt(tableOffset)
      val vtableSize = bb.getShort(vtableOffset).toInt()

      val __offset_enabled = if (vtableSize > 4) bb.getShort(vtableOffset + 4).toInt() else 0
      val __offset_sendVelocity = if (vtableSize > 6) bb.getShort(vtableOffset + 6).toInt() else 0
      val __offset_controllerTrackingFallback = if (vtableSize > 8) bb.getShort(vtableOffset + 8).toInt() else 0
      val __offset_controllerTrackingFallbackPoseDeadzone = if (vtableSize > 10) bb.getShort(vtableOffset + 10).toInt() else 0
      val __offset_controllerTrackingFallbackInterpolation = if (vtableSize > 12) bb.getShort(vtableOffset + 12).toInt() else 0
      val __offset_controllerTrackingFallbackInterpolationDuration = if (vtableSize > 14) bb.getShort(vtableOffset + 14).toInt() else 0

      return ChangeDriverSettingsRequest(
              enabled = if (__offset_enabled != 0) bb.get(tableOffset + __offset_enabled) != 0.toByte() else false,
              sendVelocity = if (__offset_sendVelocity != 0) bb.get(tableOffset + __offset_sendVelocity) != 0.toByte() else false,
              controllerTrackingFallback = if (__offset_controllerTrackingFallback != 0) bb.get(tableOffset + __offset_controllerTrackingFallback) != 0.toByte() else false,
              controllerTrackingFallbackPoseDeadzone = if (__offset_controllerTrackingFallbackPoseDeadzone != 0) bb.getFloat(tableOffset + __offset_controllerTrackingFallbackPoseDeadzone) else 0.0f,
              controllerTrackingFallbackInterpolation = if (__offset_controllerTrackingFallbackInterpolation != 0) bb.get(tableOffset + __offset_controllerTrackingFallbackInterpolation) != 0.toByte() else false,
              controllerTrackingFallbackInterpolationDuration = if (__offset_controllerTrackingFallbackInterpolationDuration != 0) bb.getFloat(tableOffset + __offset_controllerTrackingFallbackInterpolationDuration) else 0.0f
          )
    }
  }
}

public enum class DriverConnectionState(
  public val `value`: UByte,
) {
  UNSUPPORTED(0.toUByte()),
  DISABLED(1.toUByte()),
  WAITING(2.toUByte()),
  CONNECTED(3.toUByte()),
  ;

  public companion object {
    public fun fromValue(`value`: UByte): DriverConnectionState? = entries.firstOrNull { it.value == value }
  }
}

public class DriverStatusRequest : RpcMessage {
  public fun encode(builder: FlatBufferWriter): Int {
    builder.startTable(0)
    return builder.endTable()
  }

  public companion object {
    public fun decode(bb: FlatBufferReader, tableOffset: Int): DriverStatusRequest = DriverStatusRequest()
  }
}

public data class DriverStatusChangeResponse(
  public val state: DriverConnectionState = DriverConnectionState.UNSUPPORTED,
) : RpcMessage {
  public fun encode(builder: FlatBufferWriter): Int {

    builder.startTable(1)
    builder.addByte(0, state.value.toByte(), 0)
    return builder.endTable()
  }

  public companion object {
    public fun decode(bb: FlatBufferReader, tableOffset: Int): DriverStatusChangeResponse {
      val vtableOffset = tableOffset - bb.getInt(tableOffset)
      val vtableSize = bb.getShort(vtableOffset).toInt()

      val __offset_state = if (vtableSize > 4) bb.getShort(vtableOffset + 4).toInt() else 0

      return DriverStatusChangeResponse(
              state = if (__offset_state != 0) DriverConnectionState.fromValue(bb.get(tableOffset + __offset_state).toUByte()) ?: DriverConnectionState.UNSUPPORTED else DriverConnectionState.UNSUPPORTED
          )
    }
  }
}
