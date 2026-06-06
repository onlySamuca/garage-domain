package bernadellius.daas.garage.domain.json;

import java.lang.reflect.Type;

import bernadellius.daas.garage.domain.VehicleStatus;
import jakarta.json.bind.serializer.DeserializationContext;
import jakarta.json.bind.serializer.JsonbDeserializer;
import jakarta.json.stream.JsonParser;

/**
 * JsonbDeserializer implementation for {@link VehicleStatus}.
 *
 * @since 0.1.0
 */
public class VehicleStatusDeserializer implements JsonbDeserializer<VehicleStatus>
{
    @Override
    public VehicleStatus deserialize(JsonParser parser, DeserializationContext ctx, Type rtType)
    {
        return VehicleStatus.from(parser.getString());
    }
}
