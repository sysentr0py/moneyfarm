package com.moneyfarm.data.mappers.appointment;

import androidx.constraintlayout.core.motion.utils.TypedValues;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.moneyfarm.data.publicApi.AppointmentCategories;
import com.moneyfarm.domain.entities.appointment.AppointmentCategoryEntity;
import com.moneyfarm.domain.entities.appointment.AppointmentCommons;
import com.moneyfarm.domain.mapper.Mapper;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: AppointmentCategoryMapper.kt */
@Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001B\u000f\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u00032\u0006\u0010\t\u001a\u00020\u0002H\u0016J\u0010\u0010\n\u001a\u00020\u00022\u0006\u0010\u000b\u001a\u00020\u0003H\u0016R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\f"}, d2 = {"Lcom/moneyfarm/data/mappers/appointment/AppointmentCategoryMapper;", "Lcom/moneyfarm/domain/mapper/Mapper;", "Lcom/moneyfarm/data/publicApi/AppointmentCategories$Category;", "Lcom/moneyfarm/domain/entities/appointment/AppointmentCategoryEntity;", "categoryTypeMapper", "Lcom/moneyfarm/data/mappers/appointment/AppointmentCategoryTypeMapper;", "<init>", "(Lcom/moneyfarm/data/mappers/appointment/AppointmentCategoryTypeMapper;)V", "mapFrom", "from", "mapTo", TypedValues.TransitionType.S_TO, "data_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes9.dex */
public final class AppointmentCategoryMapper implements Mapper<AppointmentCategories.Category, AppointmentCategoryEntity> {
    private final AppointmentCategoryTypeMapper categoryTypeMapper;

    /* compiled from: AppointmentCategoryMapper.kt */
    @Metadata(k = 3, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes9.dex */
    public static final /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[AppointmentCategories.Category.Type.values().length];
            try {
                iArr[AppointmentCategories.Category.Type.Phone.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[AppointmentCategories.Category.Type.Video.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    public AppointmentCategoryMapper(AppointmentCategoryTypeMapper categoryTypeMapper) {
        Intrinsics.checkNotNullParameter(categoryTypeMapper, "categoryTypeMapper");
        this.categoryTypeMapper = categoryTypeMapper;
    }

    @Override // com.moneyfarm.domain.mapper.Mapper
    public AppointmentCategoryEntity mapFrom(AppointmentCategories.Category from) {
        AppointmentCommons.Type type;
        Intrinsics.checkNotNullParameter(from, "from");
        AppointmentCommons.Category mapFrom = this.categoryTypeMapper.mapFrom(from.getCategory());
        List<AppointmentCategories.Category.Type> types = from.getTypes();
        ArrayList arrayList = new ArrayList();
        for (AppointmentCategories.Category.Type type2 : types) {
            int i = type2 == null ? -1 : WhenMappings.$EnumSwitchMapping$0[type2.ordinal()];
            if (i == 1) {
                type = AppointmentCommons.Type.Phone;
            } else {
                type = i != 2 ? null : AppointmentCommons.Type.Video;
            }
            if (type != null) {
                arrayList.add(type);
            }
        }
        return new AppointmentCategoryEntity(mapFrom, arrayList, from.getImmediateCallback());
    }

    @Override // com.moneyfarm.domain.mapper.Mapper
    public AppointmentCategories.Category mapTo(AppointmentCategoryEntity to) {
        Intrinsics.checkNotNullParameter(to, "to");
        throw new IllegalStateException("Mapper not supported");
    }
}
