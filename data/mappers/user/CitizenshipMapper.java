package com.moneyfarm.data.mappers.user;

import androidx.constraintlayout.core.motion.utils.TypedValues;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.moneyfarm.data.publicApi.user.CitizenshipDto;
import com.moneyfarm.data.publicApi.user.IdentifierDto;
import com.moneyfarm.domain.entities.user.Citizenship;
import com.moneyfarm.domain.entities.user.CitizenshipIdentifier;
import com.moneyfarm.domain.mapper.Mapper;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: CitizenshipMapper.kt */
@Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0000\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001B\u000f\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u00032\u0006\u0010\t\u001a\u00020\u0002H\u0016J\u0010\u0010\n\u001a\u00020\u00022\u0006\u0010\u000b\u001a\u00020\u0003H\u0016R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\f"}, d2 = {"Lcom/moneyfarm/data/mappers/user/CitizenshipMapper;", "Lcom/moneyfarm/domain/mapper/Mapper;", "Lcom/moneyfarm/data/publicApi/user/CitizenshipDto;", "Lcom/moneyfarm/domain/entities/user/Citizenship;", "identifierMapper", "Lcom/moneyfarm/data/mappers/user/CitizenshipIdentifierMapper;", "<init>", "(Lcom/moneyfarm/data/mappers/user/CitizenshipIdentifierMapper;)V", "mapFrom", "from", "mapTo", TypedValues.TransitionType.S_TO, "data_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes9.dex */
public final class CitizenshipMapper implements Mapper<CitizenshipDto, Citizenship> {
    private final CitizenshipIdentifierMapper identifierMapper;

    public CitizenshipMapper(CitizenshipIdentifierMapper identifierMapper) {
        Intrinsics.checkNotNullParameter(identifierMapper, "identifierMapper");
        this.identifierMapper = identifierMapper;
    }

    @Override // com.moneyfarm.domain.mapper.Mapper
    public Citizenship mapFrom(CitizenshipDto from) {
        Intrinsics.checkNotNullParameter(from, "from");
        String countryCode = from.getCountryCode();
        List<IdentifierDto> identifiers = from.getIdentifiers();
        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(identifiers, 10));
        Iterator<T> it = identifiers.iterator();
        while (it.hasNext()) {
            arrayList.add(this.identifierMapper.mapFrom((IdentifierDto) it.next()));
        }
        return new Citizenship(countryCode, arrayList);
    }

    @Override // com.moneyfarm.domain.mapper.Mapper
    public CitizenshipDto mapTo(Citizenship to) {
        Intrinsics.checkNotNullParameter(to, "to");
        String isoCountryCode = to.getIsoCountryCode();
        List<CitizenshipIdentifier> identifiers = to.getIdentifiers();
        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(identifiers, 10));
        Iterator<T> it = identifiers.iterator();
        while (it.hasNext()) {
            arrayList.add(this.identifierMapper.mapTo((CitizenshipIdentifier) it.next()));
        }
        return new CitizenshipDto(isoCountryCode, arrayList);
    }
}
