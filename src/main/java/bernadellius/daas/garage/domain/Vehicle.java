package bernadellius.daas.garage.domain;

import static java.util.Objects.nonNull;

import java.time.ZonedDateTime;
import java.util.Objects;

import bernadellius.daas.garage.domain.json.VehicleStatusDeserializer;
import bernadellius.daas.garage.domain.json.VehicleStatusSerializer;
import jakarta.json.bind.annotation.JsonbDateFormat;
import jakarta.json.bind.annotation.JsonbPropertyOrder;
import jakarta.json.bind.annotation.JsonbTypeDeserializer;
import jakarta.json.bind.annotation.JsonbTypeSerializer;

/**
 * Vehicle domain class.
 *
 * @since 0.1.0
 */
@JsonbPropertyOrder({ "id", "status", "type", "createdAt", "createdByApplicationId", "createdByUserId", "createdWithTokenId", "lastModifiedAt", "lastModifiedByApplicationId",
        "lastModifiedByUserId", "lastModifiedWithTokenId" })
public class Vehicle
{
    private String id;
    @JsonbTypeSerializer(VehicleStatusSerializer.class)
    @JsonbTypeDeserializer(VehicleStatusDeserializer.class)
    private VehicleStatus status;
    private String type;
    @JsonbDateFormat("yyyy-MM-dd'T'HH:mm:ss.SSSXXX")
    private ZonedDateTime createdAt;
    private String createdByApplicationId;
    private String createdByUserId;
    private String createdWithTokenId;
    @JsonbDateFormat("yyyy-MM-dd'T'HH:mm:ss.SSSXXX")
    private ZonedDateTime lastModifiedAt;
    private String lastModifiedByApplicationId;
    private String lastModifiedByUserId;
    private String lastModifiedWithTokenId;

    public Vehicle()
    {
    }

    public Vehicle(String id, VehicleStatus status, String type, ZonedDateTime createdAt, String createdByApplicationId, String createdByUserId, String createdWithTokenId,
            ZonedDateTime lastModifiedAt, String lastModifiedByApplicationId, String lastModifiedByUserId, String lastModifiedWithTokenId)
    {
        this.id = id;
        this.status = status;
        this.type = type;
        this.createdAt = createdAt;
        this.createdByApplicationId = createdByApplicationId;
        this.createdByUserId = createdByUserId;
        this.createdWithTokenId = createdWithTokenId;
        this.lastModifiedAt = lastModifiedAt;
        this.lastModifiedByApplicationId = lastModifiedByApplicationId;
        this.lastModifiedByUserId = lastModifiedByUserId;
        this.lastModifiedWithTokenId = lastModifiedWithTokenId;
    }

    public String getId()
    {
        return id;
    }

    public Vehicle setId(String id)
    {
        this.id = id;
        return this;
    }

    public VehicleStatus getStatus()
    {
        return status;
    }

    public Vehicle setStatus(VehicleStatus status)
    {
        this.status = status;
        return this;
    }

    public String getType()
    {
        return type;
    }

    public Vehicle setType(String type)
    {
        this.type = type;
        return this;
    }

    public ZonedDateTime getCreatedAt()
    {
        return createdAt;
    }

    public Vehicle setCreatedAt(ZonedDateTime createdAt)
    {
        this.createdAt = createdAt;
        return this;
    }

    public String getCreatedByApplicationId()
    {
        return createdByApplicationId;
    }

    public Vehicle setCreatedByApplicationId(String createdByApplicationId)
    {
        this.createdByApplicationId = createdByApplicationId;
        return this;
    }

    public String getCreatedByUserId()
    {
        return createdByUserId;
    }

    public Vehicle setCreatedByUserId(String createdByUserId)
    {
        this.createdByUserId = createdByUserId;
        return this;
    }

    public String getCreatedWithTokenId()
    {
        return createdWithTokenId;
    }

    public Vehicle setCreatedWithTokenId(String createdWithTokenId)
    {
        this.createdWithTokenId = createdWithTokenId;
        return this;
    }

    public ZonedDateTime getLastModifiedAt()
    {
        return lastModifiedAt;
    }

    public Vehicle setLastModifiedAt(ZonedDateTime lastModifiedAt)
    {
        this.lastModifiedAt = lastModifiedAt;
        return this;
    }

    public String getLastModifiedByApplicationId()
    {
        return lastModifiedByApplicationId;
    }

    public Vehicle setLastModifiedByApplicationId(String lastModifiedByApplicationId)
    {
        this.lastModifiedByApplicationId = lastModifiedByApplicationId;
        return this;
    }

    public String getLastModifiedByUserId()
    {
        return lastModifiedByUserId;
    }

    public Vehicle setLastModifiedByUserId(String lastModifiedByUserId)
    {
        this.lastModifiedByUserId = lastModifiedByUserId;
        return this;
    }

    public String getLastModifiedWithTokenId()
    {
        return lastModifiedWithTokenId;
    }

    public Vehicle setLastModifiedWithTokenId(String lastModifiedWithTokenId)
    {
        this.lastModifiedWithTokenId = lastModifiedWithTokenId;
        return this;
    }

    public static Builder builder()
    {
        return new Builder();
    }

    public static final class Builder
    {
        private String id;
        private VehicleStatus status;
        private String type;
        private ZonedDateTime createdAt;
        private String createdByApplicationId;
        private String createdByUserId;
        private String createdWithTokenId;
        private ZonedDateTime lastModifiedAt;
        private String lastModifiedByApplicationId;
        private String lastModifiedByUserId;
        private String lastModifiedWithTokenId;

        public Builder from(Vehicle other) // Copy constructor
        {
            if (other != null)
            {
                this.id = other.id;
                this.status = other.status;
                this.type = other.type;
                this.createdAt = other.createdAt;
                this.createdByApplicationId = other.createdByApplicationId;
                this.createdByUserId = other.createdByUserId;
                this.createdWithTokenId = other.createdWithTokenId;
                this.lastModifiedAt = other.lastModifiedAt;
                this.lastModifiedByApplicationId = other.lastModifiedByApplicationId;
                this.lastModifiedByUserId = other.lastModifiedByUserId;
                this.lastModifiedWithTokenId = other.lastModifiedWithTokenId;
            }

            return this;
        }

        public Builder merge(Vehicle current, Vehicle other) // Copy constructor
        {
            if (current != null)
            {
                this.id = nonNull(other.id) ? other.id : current.id;
                this.status = nonNull(other.status) ? other.status : current.status;
                this.type = nonNull(other.type) ? other.type : current.type;
                this.createdAt = nonNull(other.createdAt) ? other.createdAt : current.createdAt;
                this.createdByApplicationId = nonNull(other.createdByApplicationId) ? other.createdByApplicationId : current.createdByApplicationId;
                this.createdByUserId = nonNull(other.createdByUserId) ? other.createdByUserId : current.createdByUserId;
                this.createdWithTokenId = nonNull(other.createdWithTokenId) ? other.createdWithTokenId : current.createdWithTokenId;
                this.lastModifiedAt = nonNull(other.lastModifiedAt) ? other.lastModifiedAt : current.lastModifiedAt;
                this.lastModifiedByApplicationId = nonNull(other.lastModifiedByApplicationId) ? other.lastModifiedByApplicationId : current.lastModifiedByApplicationId;
                this.lastModifiedByUserId = nonNull(other.lastModifiedByUserId) ? other.lastModifiedByUserId : current.lastModifiedByUserId;
                this.lastModifiedWithTokenId = nonNull(other.lastModifiedWithTokenId) ? other.lastModifiedWithTokenId : current.lastModifiedWithTokenId;
            }

            return this;
        }

        public Builder withId(String id)
        {
            this.id = id;
            return this;
        }

        public Builder withStatus(VehicleStatus status)
        {
            this.status = status;
            return this;
        }

        public Builder withType(String type)
        {
            this.type = type;
            return this;
        }

        public Builder withCreatedAt(ZonedDateTime createdAt)
        {
            this.createdAt = createdAt;
            return this;
        }

        public Builder withCreatedByApplicationId(String createdByApplicationId)
        {
            this.createdByApplicationId = createdByApplicationId;
            return this;
        }

        public Builder withCreatedByUserId(String createdByUserId)
        {
            this.createdByUserId = createdByUserId;
            return this;
        }

        public Builder withCreatedWithTokenId(String createdWithTokenId)
        {
            this.createdWithTokenId = createdWithTokenId;
            return this;
        }

        public Builder withLastModifiedAt(ZonedDateTime lastModifiedAt)
        {
            this.lastModifiedAt = lastModifiedAt;
            return this;
        }

        public Builder withLastModifiedByApplicationId(String lastModifiedByApplicationId)
        {
            this.lastModifiedByApplicationId = lastModifiedByApplicationId;
            return this;
        }

        public Builder withLastModifiedByUserId(String lastModifiedByUserId)
        {
            this.lastModifiedByUserId = lastModifiedByUserId;
            return this;
        }

        public Builder withLastModifiedWithTokenId(String lastModifiedWithTokenId)
        {
            this.lastModifiedWithTokenId = lastModifiedWithTokenId;
            return this;
        }

        public Vehicle build()
        {
            return new Vehicle(id, status, type, createdAt, createdByApplicationId, createdByUserId, createdWithTokenId, lastModifiedAt, lastModifiedByApplicationId,
                    lastModifiedByUserId, lastModifiedWithTokenId);
        }
    }

    @Override
    public int hashCode()
    {
        return Objects
                .hash(id, status, type, createdAt, createdByApplicationId, createdByUserId, createdWithTokenId, lastModifiedAt, lastModifiedByApplicationId, lastModifiedByUserId,
                        lastModifiedWithTokenId);
    }

    @Override
    public boolean equals(Object obj)
    {
        if (this == obj)
            return true;
        if (obj == null)
            return false;
        if (getClass() != obj.getClass())
            return false;
        Vehicle other = (Vehicle) obj;
        return Objects.equals(id, other.id) && Objects.equals(status, other.status) && Objects.equals(type, other.type) && Objects.equals(createdAt, other.createdAt)
                && Objects.equals(createdByApplicationId, other.createdByApplicationId) && Objects.equals(createdByUserId, other.createdByUserId)
                && Objects.equals(createdWithTokenId, other.createdWithTokenId) && Objects.equals(lastModifiedAt, other.lastModifiedAt)
                && Objects.equals(lastModifiedByApplicationId, other.lastModifiedByApplicationId) && Objects.equals(lastModifiedByUserId, other.lastModifiedByUserId)
                && Objects.equals(lastModifiedWithTokenId, other.lastModifiedWithTokenId);
    }

    @Override
    public String toString()
    {
        return "Vehicle [id=" + id + ", status=" + status + ", type=" + type + ", createdAt=" + createdAt + ", createdByApplicationId=" + createdByApplicationId
                + ", createdByUserId=" + createdByUserId + ", createdWithTokenId=" + createdWithTokenId + ", lastModifiedAt=" + lastModifiedAt + ", lastModifiedByApplicationId="
                + lastModifiedByApplicationId + ", lastModifiedByUserId=" + lastModifiedByUserId + ", lastModifiedWithTokenId=" + lastModifiedWithTokenId + "]";
    }
}
