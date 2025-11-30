package com.moneyfarm.data.mappers.appointment;

import androidx.constraintlayout.core.motion.utils.TypedValues;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.moneyfarm.data.mappers.UnsupportedMapperSideException;
import com.moneyfarm.domain.entities.appointment.AppointmentCommons;
import com.moneyfarm.domain.mapper.Mapper;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: AppointmentHostTypeMapper.kt */
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\b\u0007\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001B\u0007¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0006\u001a\u00020\u00032\u0006\u0010\u0007\u001a\u00020\u0002H\u0016J\u0010\u0010\b\u001a\u00020\u00022\u0006\u0010\t\u001a\u00020\u0003H\u0016¨\u0006\n"}, d2 = {"Lcom/moneyfarm/data/mappers/appointment/AppointmentHostTypeMapper;", "Lcom/moneyfarm/domain/mapper/Mapper;", "", "Lcom/moneyfarm/domain/entities/appointment/AppointmentCommons$HostType;", "<init>", "()V", "mapFrom", "from", "mapTo", TypedValues.TransitionType.S_TO, "data_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes9.dex */
public final class AppointmentHostTypeMapper implements Mapper<String, AppointmentCommons.HostType> {
    @Override // com.moneyfarm.domain.mapper.Mapper
    public AppointmentCommons.HostType mapFrom(String from) {
        Intrinsics.checkNotNullParameter(from, "from");
        return Intrinsics.areEqual(from, "consultant") ? AppointmentCommons.HostType.Consultant : Intrinsics.areEqual(from, "team") ? AppointmentCommons.HostType.Team : AppointmentCommons.HostType.Unknown;
    }

    @Override // com.moneyfarm.domain.mapper.Mapper
    public String mapTo(AppointmentCommons.HostType to) {
        Intrinsics.checkNotNullParameter(to, "to");
        throw new UnsupportedMapperSideException();
    }
}
