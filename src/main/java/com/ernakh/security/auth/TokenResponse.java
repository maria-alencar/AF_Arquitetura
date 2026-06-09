/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.ernakh.security.auth;

import com.ernakh.security.user.Role;

public record TokenResponse(
        String token,
        String type,
        String username,
        Role role
) {}