# SPDX-License-Identifier: MIT
SUMMARY = "RubyGem: terminal-table"
DESCRIPTION = "Simple, feature rich ascii table generation library"
HOMEPAGE = "https://github.com/tj/terminal-table"

LICENSE = "MIT"
LIC_FILES_CHKSUM = "file://LICENSE.txt;md5=1be7620aed40ef7f9125c19d23513d14"

EXTRA_DEPENDS:append = " "
EXTRA_RDEPENDS:append = " "

DEPENDS:class-native += "\
    rubygems-unicode-display-width-native \
"

GEM_INSTALL_FLAGS:append = " "

SRC_URI[md5sum] = "fdefab8e7858268d1b38e7cbd94724a9"
SRC_URI[sha256sum] = "420b206116f1c8c68719814100ed760c57c61e12ae250f973a904b55f45c3266"

GEM_NAME = "terminal-table"

inherit rubygems
inherit rubygentest
inherit pkgconfig

RDEPENDS:${PN}:class-target += "\
    rubygems-unicode-display-width \
"

BBCLASSEXTEND = "native"
