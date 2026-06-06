package bernadellius.daas.garage.domain.json;

import bernadellius.daas.garage.domain.VehicleStatus;
import jakarta.json.bind.serializer.JsonbSerializer;
import jakarta.json.bind.serializer.SerializationContext;
import jakarta.json.stream.JsonGenerator;

/**
 * JsonbSerializer implementation for {@link VehicleStatus}, make the string value lower case.
 *
 * @since 0.1.0
 */
public class VehicleStatusSerializer implements JsonbSerializer<VehicleStatus>
{
    @Override
    public void serialize(VehicleStatus obj, JsonGenerator generator, SerializationContext ctx)
    {
        generator.write(obj.toString().toLowerCase());
    }
}
