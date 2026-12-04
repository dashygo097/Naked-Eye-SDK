plugins {
    `cpp-library`
}

library {
    targetMachines.add(machines.macOS.architecture("aarch64"))
}
