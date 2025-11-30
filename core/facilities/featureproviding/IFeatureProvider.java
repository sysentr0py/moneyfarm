package com.moneyfarm.core.facilities.featureproviding;

import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.exifinterface.media.ExifInterface;
import com.google.firebase.perf.util.Constants;
import com.moneyfarm.domain.entities.PlatformEntity;
import com.moneyfarm.domain.entities.user.UserEntity;
import io.sentry.SentryBaseEvent;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.reflect.KClass;

/* compiled from: IFeatureProvider.kt */
@Metadata(d1 = {"\u0000J\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\bf\u0018\u00002\u00020\u0001J\u0017\u0010\u0002\u001a\u0004\u0018\u00010\u00032\u0006\u0010\u0004\u001a\u00020\u0005H&¢\u0006\u0002\u0010\u0006J/\u0010\u0007\u001a\u0004\u0018\u0001H\b\"\b\b\u0000\u0010\b*\u00020\u00012\u0006\u0010\u0004\u001a\u00020\u00052\f\u0010\t\u001a\b\u0012\u0004\u0012\u0002H\b0\nH&¢\u0006\u0002\u0010\u000bJ/\u0010\f\u001a\u0004\u0018\u0001H\b\"\b\b\u0000\u0010\b*\u00020\u00012\u0006\u0010\u0004\u001a\u00020\u00052\f\u0010\t\u001a\b\u0012\u0004\u0012\u0002H\b0\nH&¢\u0006\u0002\u0010\u000bJ\u001e\u0010\r\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u00102\f\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u000e0\u0012H&J(\u0010\u0013\u001a\u00020\u000e2\b\u0010\u0014\u001a\u0004\u0018\u00010\u00152\u0006\u0010\u0016\u001a\u00020\u00172\f\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u000e0\u0012H&J\b\u0010\u0018\u001a\u00020\u000eH&JR\u0010\u0019\u001a\u0014\u0012\u0006\u0012\u0004\u0018\u0001H\u001b\u0012\u0006\u0012\u0004\u0018\u0001H\u001c\u0018\u00010\u001a\"\b\b\u0000\u0010\u001b*\u00020\u0001\"\b\b\u0001\u0010\u001c*\u00020\u00012\u0006\u0010\u0004\u001a\u00020\u00052\f\u0010\u001d\u001a\b\u0012\u0004\u0012\u0002H\u001b0\n2\f\u0010\u001e\u001a\b\u0012\u0004\u0012\u0002H\u001c0\nH&¨\u0006\u001fÀ\u0006\u0003"}, d2 = {"Lcom/moneyfarm/core/facilities/featureproviding/IFeatureProvider;", "", Constants.ENABLE_DISABLE, "", "feature", "Lcom/moneyfarm/core/facilities/featureproviding/Feature;", "(Lcom/moneyfarm/core/facilities/featureproviding/Feature;)Ljava/lang/Boolean;", "getBehaviourValueOrNull", ExifInterface.GPS_DIRECTION_TRUE, "kClass", "Lkotlin/reflect/KClass;", "(Lcom/moneyfarm/core/facilities/featureproviding/Feature;Lkotlin/reflect/KClass;)Ljava/lang/Object;", "getBehaviourConfigOrNull", "setUser", "", SentryBaseEvent.JsonKeys.USER, "Lcom/moneyfarm/domain/entities/user/UserEntity;", "onComplete", "Lkotlin/Function0;", "setGuest", "guestId", "", "platform", "Lcom/moneyfarm/domain/entities/PlatformEntity;", "reset", "getBehaviourValueConfigOrNull", "Lkotlin/Pair;", "Value", "Config", "valueKClass", "configKClass", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes9.dex */
public interface IFeatureProvider {
    <T> T getBehaviourConfigOrNull(Feature feature, KClass<T> kClass);

    <Value, Config> Pair<Value, Config> getBehaviourValueConfigOrNull(Feature feature, KClass<Value> valueKClass, KClass<Config> configKClass);

    <T> T getBehaviourValueOrNull(Feature feature, KClass<T> kClass);

    Boolean isEnabled(Feature feature);

    void reset();

    void setGuest(String guestId, PlatformEntity platform, Function0<Unit> onComplete);

    void setUser(UserEntity user, Function0<Unit> onComplete);
}
