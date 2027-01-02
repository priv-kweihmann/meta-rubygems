# SPDX-License-Identifier: MIT
SUMMARY = "RubyGem: simpleidn"
DESCRIPTION = "This gem allows easy conversion from punycode ACE strings to unicode UTF-8 strings and vice-versa."
HOMEPAGE = "https://github.com/mmriis/simpleidn"

LICENSE = "MIT"
LIC_FILES_CHKSUM = "file://LICENCE;md5=125a8c5aa0f0043945e84c8bdbf84257"

EXTRA_DEPENDS:append = " "
EXTRA_RDEPENDS:append = " "

GEM_INSTALL_FLAGS:append = " "

SRC_URI[md5sum] = "41fe664e6c054cff8e3be01572b51c18"
SRC_URI[sha256sum] = "8d33fd01efad2db2dfbb14547bbe083d03aa73a0e7350d3076f325729548d2d8"

GEM_NAME = "simpleidn"

inherit rubygems
inherit rubygentest
inherit pkgconfig

BBCLASSEXTEND = "native"
