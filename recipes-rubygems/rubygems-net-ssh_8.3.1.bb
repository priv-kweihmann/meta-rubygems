# SPDX-License-Identifier: MIT
SUMMARY = "RubyGem: net-ssh"
DESCRIPTION = "Net::SSH: a pure-Ruby implementation of the SSH2 client protocol"
HOMEPAGE = "https://github.com/net-ssh/net-ssh"

LICENSE = "MIT"
LIC_FILES_CHKSUM = "file://LICENSE.txt;md5=6c99c0cc0901fbc3607fe997f9898d69"

EXTRA_DEPENDS:append = " "
EXTRA_RDEPENDS:append = " "

DEPENDS:class-native += "\
    rubygems-logger-native \
    rubygems-openssl-native \
"

GEM_INSTALL_FLAGS:append = " "

SRC_URI[md5sum] = "9b7906f201bf5633bf1914e17fdbeb0a"
SRC_URI[sha256sum] = "4b17221e8c2e17714389261657d0638f8caed497db7326049462ebd73d13f46d"

GEM_NAME = "net-ssh"

inherit rubygems
inherit rubygentest
inherit pkgconfig

RDEPENDS:${PN}:class-target += "\
    rubygems-logger \
    rubygems-openssl \
"

BBCLASSEXTEND = "native"
