package solarxr_protocol.rpc

import dev.slimevr.fbscodegen.runtime.FlatBufferReader
import dev.slimevr.fbscodegen.runtime.FlatBufferWriter
import kotlin.Boolean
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
) : RpcMessage {
  public fun encode(builder: FlatBufferWriter): Int {

    builder.startTable(3)
    builder.addBoolean(0, enabled, false)
    builder.addBoolean(1, sendVelocity, false)
    builder.addBoolean(2, controllerTrackingFallback, false)
    return builder.endTable()
  }

  public companion object {
    public fun decode(bb: FlatBufferReader, tableOffset: Int): DriverSettingsResponse {
      val vtableOffset = tableOffset - bb.getInt(tableOffset)
      val vtableSize = bb.getShort(vtableOffset).toInt()

      val __offset_enabled = if (vtableSize > 4) bb.getShort(vtableOffset + 4).toInt() else 0
      val __offset_sendVelocity = if (vtableSize > 6) bb.getShort(vtableOffset + 6).toInt() else 0
      val __offset_controllerTrackingFallback = if (vtableSize > 8) bb.getShort(vtableOffset + 8).toInt() else 0

      return DriverSettingsResponse(
              enabled = if (__offset_enabled != 0) bb.get(tableOffset + __offset_enabled) != 0.toByte() else false,
              sendVelocity = if (__offset_sendVelocity != 0) bb.get(tableOffset + __offset_sendVelocity) != 0.toByte() else false,
              controllerTrackingFallback = if (__offset_controllerTrackingFallback != 0) bb.get(tableOffset + __offset_controllerTrackingFallback) != 0.toByte() else false
          )
    }
  }
}

public data class ChangeDriverSettingsRequest(
  public val enabled: Boolean = false,
  public val sendVelocity: Boolean = false,
  public val controllerTrackingFallback: Boolean = false,
) : RpcMessage {
  public fun encode(builder: FlatBufferWriter): Int {

    builder.startTable(3)
    builder.addBoolean(0, enabled, false)
    builder.addBoolean(1, sendVelocity, false)
    builder.addBoolean(2, controllerTrackingFallback, false)
    return builder.endTable()
  }

  public companion object {
    public fun decode(bb: FlatBufferReader, tableOffset: Int): ChangeDriverSettingsRequest {
      val vtableOffset = tableOffset - bb.getInt(tableOffset)
      val vtableSize = bb.getShort(vtableOffset).toInt()

      val __offset_enabled = if (vtableSize > 4) bb.getShort(vtableOffset + 4).toInt() else 0
      val __offset_sendVelocity = if (vtableSize > 6) bb.getShort(vtableOffset + 6).toInt() else 0
      val __offset_controllerTrackingFallback = if (vtableSize > 8) bb.getShort(vtableOffset + 8).toInt() else 0

      return ChangeDriverSettingsRequest(
              enabled = if (__offset_enabled != 0) bb.get(tableOffset + __offset_enabled) != 0.toByte() else false,
              sendVelocity = if (__offset_sendVelocity != 0) bb.get(tableOffset + __offset_sendVelocity) != 0.toByte() else false,
              controllerTrackingFallback = if (__offset_controllerTrackingFallback != 0) bb.get(tableOffset + __offset_controllerTrackingFallback) != 0.toByte() else false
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
