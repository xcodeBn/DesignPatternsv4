#!/bin/bash

##############################################################################
##
##  Gradle wrapper script for Unix
##  Modified to use locally installed Gradle
##
##  Author: Hassan Bazzoun
##
##############################################################################

# Use the locally installed gradle
exec gradle "$@"
