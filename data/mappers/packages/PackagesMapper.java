package com.moneyfarm.data.mappers.packages;

import androidx.constraintlayout.core.motion.utils.TypedValues;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.moneyfarm.data.mappers.UnsupportedMapperSideException;
import com.moneyfarm.data.publicApi.CustomerPackages;
import com.moneyfarm.domain.entities.packages.PackageEntity;
import com.moneyfarm.domain.entities.packages.PackageType;
import com.moneyfarm.domain.mapper.Mapper;
import java.math.BigDecimal;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

/* compiled from: PackagesMapper.kt */
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001B\u0007¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0006\u001a\u00020\u00032\u0006\u0010\u0007\u001a\u00020\u0002H\u0016J\u0010\u0010\b\u001a\u00020\u00022\u0006\u0010\t\u001a\u00020\u0003H\u0016¨\u0006\n"}, d2 = {"Lcom/moneyfarm/data/mappers/packages/PackagesMapper;", "Lcom/moneyfarm/domain/mapper/Mapper;", "Lcom/moneyfarm/data/publicApi/CustomerPackages$Item;", "Lcom/moneyfarm/domain/entities/packages/PackageEntity;", "<init>", "()V", "mapFrom", "from", "mapTo", TypedValues.TransitionType.S_TO, "data_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes9.dex */
public final class PackagesMapper implements Mapper<CustomerPackages.Item, PackageEntity> {
    @Override // com.moneyfarm.domain.mapper.Mapper
    public PackageEntity mapFrom(CustomerPackages.Item from) {
        PackageType packageType;
        Intrinsics.checkNotNullParameter(from, "from");
        String id = from.getId();
        PackageType[] values = PackageType.values();
        int length = values.length;
        int i = 0;
        while (true) {
            if (i >= length) {
                packageType = null;
                break;
            }
            packageType = values[i];
            PackageType packageType2 = packageType;
            if (id != null && StringsKt.equals(id, packageType2.getKey(), true)) {
                break;
            }
            i++;
        }
        PackageType packageType3 = packageType;
        if (packageType3 == null) {
            packageType3 = PackageType.Undefined;
        }
        BigDecimal bigDecimal = new BigDecimal(String.valueOf(from.getMinAmount().doubleValue()));
        Number maxAmount = from.getMaxAmount();
        return new PackageEntity(packageType3, bigDecimal, maxAmount != null ? new BigDecimal(String.valueOf(maxAmount.doubleValue())) : null);
    }

    @Override // com.moneyfarm.domain.mapper.Mapper
    public CustomerPackages.Item mapTo(PackageEntity to) {
        Intrinsics.checkNotNullParameter(to, "to");
        throw new UnsupportedMapperSideException();
    }
}
