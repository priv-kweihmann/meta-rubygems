# SPDX-License-Identifier: MIT
SUMMARY = "RubyGem: plist"
DESCRIPTION = "Plist is a library to manipulate Property List files, also known as plists"
HOMEPAGE = "https://github.com/patsplat/plist"

LICENSE = "MIT"
LIC_FILES_CHKSUM = "file://LICENSE.txt;md5=e8d008d5070d56bbd0361ddc7178b9e4"

EXTRA_DEPENDS:append = " "
EXTRA_RDEPENDS:append = " "

GEM_INSTALL_FLAGS:append = " "

SRC_URI[md5sum] = "f23d6f65181597f87479c89579bbb4ef"
SRC_URI[sha256sum] = "97b60da3572a281d3247b615648a5a05d6b143ec5c90b33bce54fb0aa283606f"

GEM_NAME = "plist"

inherit rubygems
inherit rubygentest
inherit pkgconfig

BBCLASSEXTEND = "native"
