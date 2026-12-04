plugins {
    `cpp-library`
    `cpp-unit-test`
}

library {
    targetMachines.add(machines.macOS.architecture("aarch64"))
}
