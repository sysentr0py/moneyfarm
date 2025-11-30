package com.moneyfarm.core.mappers;

import androidx.constraintlayout.core.motion.utils.TypedValues;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.moneyfarm.core.entities.CuratedContentEntity;
import com.moneyfarm.data.legacy.InAppCuratedContent;
import com.moneyfarm.domain.datasource.UserDataSource;
import com.moneyfarm.domain.entities.user.UserEntity;
import com.moneyfarm.domain.mapper.Mapper;
import com.moneyfarm.i18n.MfStringICU;
import io.sentry.ProfileChunk;
import java.util.List;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: CuratedContentMapper.kt */
@Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\t\b\u0007\u0018\u00002\u0010\u0012\u0004\u0012\u00020\u0002\u0012\u0006\u0012\u0004\u0018\u00010\u00030\u0001B\u000f\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\u0012\u0010\n\u001a\u0004\u0018\u00010\u00032\u0006\u0010\u000b\u001a\u00020\u0002H\u0016J\u0012\u0010\f\u001a\u00020\u00022\b\u0010\r\u001a\u0004\u0018\u00010\u0003H\u0016R\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\t¨\u0006\u000e"}, d2 = {"Lcom/moneyfarm/core/mappers/CuratedContentMapper;", "Lcom/moneyfarm/domain/mapper/Mapper;", "Lcom/moneyfarm/data/legacy/InAppCuratedContent;", "Lcom/moneyfarm/core/entities/CuratedContentEntity;", "userDataSource", "Lcom/moneyfarm/domain/datasource/UserDataSource;", "<init>", "(Lcom/moneyfarm/domain/datasource/UserDataSource;)V", "getUserDataSource", "()Lcom/moneyfarm/domain/datasource/UserDataSource;", "mapFrom", "from", "mapTo", TypedValues.TransitionType.S_TO, "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes9.dex */
public final class CuratedContentMapper implements Mapper<InAppCuratedContent, CuratedContentEntity> {
    public static final int $stable = 8;
    private final UserDataSource userDataSource;

    public CuratedContentMapper(UserDataSource userDataSource) {
        Intrinsics.checkNotNullParameter(userDataSource, "userDataSource");
        this.userDataSource = userDataSource;
    }

    public final UserDataSource getUserDataSource() {
        return this.userDataSource;
    }

    @Override // com.moneyfarm.domain.mapper.Mapper
    public CuratedContentEntity mapFrom(InAppCuratedContent from) {
        String str;
        String str2;
        String id;
        Intrinsics.checkNotNullParameter(from, "from");
        String id2 = from.getId();
        if (id2 == null) {
            return null;
        }
        UserEntity cachedUser = this.userDataSource.cachedUser();
        Pair[] pairArr = new Pair[3];
        pairArr[0] = TuplesKt.to("mfm-source", ProfileChunk.PLATFORM_ANDROID);
        String str3 = "";
        if (cachedUser == null || (str = cachedUser.getExternalId()) == null) {
            str = "";
        }
        pairArr[1] = TuplesKt.to("mfm-userId", str);
        if (cachedUser != null && (id = cachedUser.getId()) != null) {
            str3 = id;
        }
        pairArr[2] = TuplesKt.to("mfm-uuid", str3);
        List<? extends Pair<String, ? extends Object>> listOf = CollectionsKt.listOf((Object[]) pairArr);
        String title = from.getTitle();
        String body = from.getBody();
        String imageUrl = from.getImageUrl();
        if (imageUrl != null) {
            String str4 = imageUrl;
            if (str4.length() == 0) {
                str4 = null;
            }
            str2 = str4;
        } else {
            str2 = null;
        }
        InAppCuratedContent.CallToAction ctaPrimary = from.getCtaPrimary();
        CuratedContentEntity.Cta cta = ctaPrimary != null ? new CuratedContentEntity.Cta(ctaPrimary.getText(), MfStringICU.INSTANCE.format(ctaPrimary.getUrl(), listOf)) : null;
        InAppCuratedContent.CallToAction ctaSecondary = from.getCtaSecondary();
        return new CuratedContentEntity(id2, body, title, str2, cta, ctaSecondary != null ? new CuratedContentEntity.Cta(ctaSecondary.getText(), MfStringICU.INSTANCE.format(ctaSecondary.getUrl(), listOf)) : null);
    }

    @Override // com.moneyfarm.domain.mapper.Mapper
    public InAppCuratedContent mapTo(CuratedContentEntity to) {
        throw new IllegalStateException("Not supported");
    }
}
