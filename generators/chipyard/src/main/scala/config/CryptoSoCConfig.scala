package chipyard

import org.chipsalliance.cde.config.Config

class CryptoSoCConfig extends Config(
  new WithAES128(useAXI4=true, useBlackBox=true) ++
  new freechips.rocketchip.subsystem.WithDefaultMMIOPort ++
  new freechips.rocketchip.rocket.WithNHugeCores(1) ++
  new chipyard.config.AbstractConfig)

// CryptoSoCConfig for an FPGA board (DE10-Standard, Cyclone V 5CSXFC6).
// Main memory is a single 128 KB scratchpad at 0x8000_0000, on the memory bus
// and cacheable by the L1s: no external memory port, and a broadcast hub
// instead of the L2 (an L2 in front of on-chip SRAM as fast as itself only
// costs area; the default 512 KB one does not even fit the device). Core,
// FPU, AES and peripherals are unchanged. The board preloads the scratchpad
// (fpga/de10-standard/rtl/scratchpad_mem.sv in the crypto-core repo).
class CryptoSoCFPGAConfig extends Config(
  new chipyard.config.WithBroadcastManager ++                                   // no L2
  new testchipip.soc.WithMbusScratchpad(base = 0x80000000L, size = 128 * 1024) ++
  new testchipip.soc.WithNoScratchpads ++              // drop AbstractConfig's 64 KB one at 0x0800_0000
  new freechips.rocketchip.subsystem.WithNoMemPort ++  // no axi4_mem port
  new CryptoSoCConfig)
