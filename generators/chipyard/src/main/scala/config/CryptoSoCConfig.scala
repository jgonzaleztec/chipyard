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
