# SPDX-License-Identifier: MIT
SUMMARY = "RubyGem: faraday-patron"
DESCRIPTION = "Faraday adapter for Patron"
HOMEPAGE = "https://github.com/lostisland/faraday-patron"

LICENSE = "MIT"
LIC_FILES_CHKSUM = "file://LICENSE.md;md5=20830660ee48a0c845a62aad77c18f4a"

EXTRA_DEPENDS:append = " "
EXTRA_RDEPENDS:append = " "

DEPENDS:class-native += "\
    rubygems-faraday-native \
    rubygems-patron-native \
"

GEM_INSTALL_FLAGS:append = " "

SRC_URI[md5sum] = "5bbc614adcaf95151a390df68db35443"
SRC_URI[sha256sum] = "164c2002fa8fe962521dd4f590371bf055dce76cefd9804c724135bc8aa01a90"

GEM_NAME = "faraday-patron"

inherit rubygems
inherit rubygentest
inherit pkgconfig

RDEPENDS:${PN}:class-target += "\
    rubygems-faraday \
    rubygems-patron \
"

BBCLASSEXTEND = "native"
