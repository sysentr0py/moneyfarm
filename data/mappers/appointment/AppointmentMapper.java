package com.moneyfarm.data.mappers.appointment;

import androidx.constraintlayout.core.motion.utils.TypedValues;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.moneyfarm.data.mappers.UnsupportedMapperSideException;
import com.moneyfarm.data.publicApi.Appointment;
import com.moneyfarm.domain.entities.appointment.AppointmentCommons;
import com.moneyfarm.domain.entities.appointment.AppointmentEntity;
import com.moneyfarm.domain.mapper.Mapper;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: AppointmentMapper.kt */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001B\u001f\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\t¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\f\u001a\u00020\u00032\u0006\u0010\r\u001a\u00020\u0002H\u0016J\u0010\u0010\u000e\u001a\u00020\u00022\u0006\u0010\u000f\u001a\u00020\u0003H\u0016R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\tX\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0010"}, d2 = {"Lcom/moneyfarm/data/mappers/appointment/AppointmentMapper;", "Lcom/moneyfarm/domain/mapper/Mapper;", "Lcom/moneyfarm/data/publicApi/Appointment;", "Lcom/moneyfarm/domain/entities/appointment/AppointmentEntity;", "categoryTypeMapper", "Lcom/moneyfarm/data/mappers/appointment/AppointmentCategoryTypeMapper;", "callTypeMapper", "Lcom/moneyfarm/data/mappers/appointment/AppointmentCallTypeMapper;", "hostTypeMapper", "Lcom/moneyfarm/data/mappers/appointment/AppointmentHostTypeMapper;", "<init>", "(Lcom/moneyfarm/data/mappers/appointment/AppointmentCategoryTypeMapper;Lcom/moneyfarm/data/mappers/appointment/AppointmentCallTypeMapper;Lcom/moneyfarm/data/mappers/appointment/AppointmentHostTypeMapper;)V", "mapFrom", "from", "mapTo", TypedValues.TransitionType.S_TO, "data_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes9.dex */
public final class AppointmentMapper implements Mapper<Appointment, AppointmentEntity> {
    private final AppointmentCallTypeMapper callTypeMapper;
    private final AppointmentCategoryTypeMapper categoryTypeMapper;
    private final AppointmentHostTypeMapper hostTypeMapper;

    public AppointmentMapper(AppointmentCategoryTypeMapper categoryTypeMapper, AppointmentCallTypeMapper callTypeMapper, AppointmentHostTypeMapper hostTypeMapper) {
        Intrinsics.checkNotNullParameter(categoryTypeMapper, "categoryTypeMapper");
        Intrinsics.checkNotNullParameter(callTypeMapper, "callTypeMapper");
        Intrinsics.checkNotNullParameter(hostTypeMapper, "hostTypeMapper");
        this.categoryTypeMapper = categoryTypeMapper;
        this.callTypeMapper = callTypeMapper;
        this.hostTypeMapper = hostTypeMapper;
    }

    @Override // com.moneyfarm.domain.mapper.Mapper
    public AppointmentEntity mapFrom(Appointment from) {
        Intrinsics.checkNotNullParameter(from, "from");
        String id = from.getId();
        AppointmentEntity.Host host = new AppointmentEntity.Host(from.getHost().getId(), this.hostTypeMapper.mapFrom(from.getHost().getType()));
        AppointmentCommons.Category mapFrom = this.categoryTypeMapper.mapFrom(from.getCategory());
        AppointmentCommons.Type mapFrom2 = this.callTypeMapper.mapFrom(from.getType());
        String phoneNumber = from.getPhoneNumber();
        String slot = from.getSlot();
        String reason = from.getReason();
        Appointment.Actions actions = from.getActions();
        return new AppointmentEntity(id, host, mapFrom, mapFrom2, phoneNumber, slot, reason, actions != null ? new AppointmentEntity.Actions(actions.getReschedulingUrl(), actions.getCancellationUrl()) : null);
    }

    @Override // com.moneyfarm.domain.mapper.Mapper
    public Appointment mapTo(AppointmentEntity to) {
        Intrinsics.checkNotNullParameter(to, "to");
        throw new UnsupportedMapperSideException();
    }
}
