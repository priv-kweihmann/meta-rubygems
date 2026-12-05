# SPDX-License-Identifier: MIT
SUMMARY = "RubyGem: representable"
DESCRIPTION = "Renders and parses JSON/XML/YAML documents from and to Ruby objects"
HOMEPAGE = "https://github.com/trailblazer/representable/"

LICENSE = "MIT"
LIC_FILES_CHKSUM = "file://LICENSE;md5=05037c2d4aa35dcc8c2db40a1b0e6a14"

EXTRA_DEPENDS:append = " "
EXTRA_RDEPENDS:append = " "

DEPENDS:class-native += "\
    rubygems-declarative-native \
    rubygems-trailblazer-option-native \
    rubygems-uber-native \
"

GEM_INSTALL_FLAGS:append = " "

SRC_URI[md5sum] = "99981678884464727538f549bc59a2e6"
SRC_URI[sha256sum] = "aa6d0ff190f76813ef8f629110333bc4aae68e6b985a0e850d2bc6d7a7f812fe"

GEM_NAME = "representable"

inherit rubygems
inherit rubygentest
inherit pkgconfig

RDEPENDS:${PN}:class-target += "\
    rubygems-declarative \
    rubygems-trailblazer-option \
    rubygems-uber \
"

BBCLASSEXTEND = "native"
