# SPDX-License-Identifier: MIT
SUMMARY = "RubyGem: unf"
DESCRIPTION = "This is a wrapper library to bring Unicode Normalization Form supportto Ruby/JRuby."
HOMEPAGE = "https://github.com/knu/ruby-unf"

LICENSE = "BSD-2-Clause"
LIC_FILES_CHKSUM = "file://LICENSE;md5=f82c6dbc2ac1850fd92347bda995df43"

EXTRA_DEPENDS:append = " "
EXTRA_RDEPENDS:append = " "

GEM_INSTALL_FLAGS:append = " "

SRC_URI[md5sum] = "9c6a87f280eae63e58ea1021a5be45e8"
SRC_URI[sha256sum] = "dda9bd1eb5b2b2eaaff5bff0750bcd4fdbb5c33c2dcb4810fa512d6875e6dfff"

GEM_NAME = "unf"

inherit rubygems
inherit rubygentest
inherit pkgconfig

BBCLASSEXTEND = "native"
