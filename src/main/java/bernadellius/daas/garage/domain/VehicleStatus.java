/*
 * Copyright (c) 2024-2025 Bernadellius, Inc. or its affiliates.,
 *
 * All rights reserved
 *
 * This file is a confidential property of Bernadellius or its affiliates.
 * No part thereof may be copied, reproduced, printed
 * or transmitted by any means without express written agent
 * of a legal representative of Bernadellius or its affiliates.
 *
 * Todos os direitos reservados
 *
 * Este arquivo e uma propriedade confidencial da Bernadellius ou seus afiliados.
 * Nenhuma parte do mesmo pode ser copiado, reproduzido, impresso
 * ou transmitido por qualquer meio sem autorizacao expressa e por escrito
 * de um representante legal da Bernadellius ou seus afiliados.
 *
 */

package bernadellius.daas.garage.domain;

import java.util.Objects;

/**
 * Vehicle statuses enumeration.
 *
 * @since 0.1.0
 */
public enum VehicleStatus
{
    /**
     * {@link #ACTIVE} the vehicle is active.
     */
    ACTIVE,

    /**
     * {@link #INACTIVE} the vehicle is inactive.
     */
    INACTIVE,

    ;

    /**
     * Converts from string to enumeration. Does not handle invalid values.
     * <p>
     * Will be called automatic by the JAX-RS container to deserialize enumeration parameters.
     *
     * @param name
     *            the enumeration name value
     *
     * @return a enumeration value
     */
    public static VehicleStatus fromString(String name) // Constructor from name
    {
        return from(name);
    }

    public static VehicleStatus from(String name) // Constructor from name
    {
        return Objects.nonNull(name) ? valueOf(name.toUpperCase()) : null;
    }
}
