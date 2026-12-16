package chipyard

import org.chipsalliance.cde.config.Config

class CryptoSoCConfig extends Config(
  new WithAES128(useAXI4=true, useBlackBox=true) ++
  new freechips.rocketchip.subsystem.WithDefaultMMIOPort ++
  new freechips.rocketchip.rocket.WithNHugeCores(1) ++
  new chipyard.config.AbstractConfig)

// CryptoSoCConfig sized for an FPGA board (DE10-Standard, Cyclone V 5CSXFC6).
// The default 512 KB L2 alone needs more block RAM than the device has, so it
// shrinks to 128 KB. Core, caches, scratchpad, AES and memory map are unchanged.
class CryptoSoCFPGAConfig extends Config(
  new freechips.rocketchip.subsystem.WithInclusiveCache(capacityKB=128) ++
  new CryptoSoCConfig)

// Experiment: CryptoSoCConfig with a single 128 KB scratchpad as main memory
// (at 0x8000_0000, on the memory bus, cacheable) and no L2: no external memory
// port, and a broadcast hub instead of the inclusive cache. Core, FPU, AES and
// peripherals are unchanged, to compare against CryptoSoCFPGAConfig.
class CryptoSoCScratchpadFPGAConfig extends Config(
  new chipyard.config.WithBroadcastManager ++
  new testchipip.soc.WithMbusScratchpad(base = 0x80000000L, size = 128 * 1024) ++
  new testchipip.soc.WithNoScratchpads ++
  new freechips.rocketchip.subsystem.WithNoMemPort ++
  new CryptoSoCConfig)
