package com.moneyfarm.core.facilities.implementations;

import androidx.constraintlayout.widget.ConstraintLayout;
import com.bandyer.android_sdk.client.Completion;
import com.bandyer.android_sdk.utils.provider.UserDetails;
import com.bandyer.android_sdk.utils.provider.UserDetailsProvider;
import com.iceteck.silicompressorr.FileUtils;
import com.moneyfarm.core.facilities.implementations.BandyerFacility;
import com.moneyfarm.data.publicApi.VideoCallParams;
import com.moneyfarm.domain.entities.PlatformEntity;
import com.moneyfarm.domain.entities.user.UserEntity;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import org.apache.commons.lang3.StringUtils;

/* compiled from: BandyerFacility.kt */
@Metadata(d1 = {"\u0000)\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u001c\n\u0002\u0018\u0002\n\u0000*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J*\u0010\u0002\u001a\u00020\u00032\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u00052\u0012\u0010\u0007\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\n0\t0\bH\u0016¨\u0006\u000b"}, d2 = {"com/moneyfarm/core/facilities/implementations/BandyerFacility$trackUser$2$5", "Lcom/bandyer/android_sdk/utils/provider/UserDetailsProvider;", "onUserDetailsRequested", "", "userAliases", "", "", "completion", "Lcom/bandyer/android_sdk/client/Completion;", "", "Lcom/bandyer/android_sdk/utils/provider/UserDetails;", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes9.dex */
public final class BandyerFacility$trackUser$2$5 implements UserDetailsProvider {
    final /* synthetic */ UserEntity $user;
    final /* synthetic */ VideoCallParams $videoCallParams;

    /* compiled from: BandyerFacility.kt */
    @Metadata(k = 3, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes9.dex */
    public static final /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[PlatformEntity.values().length];
            try {
                iArr[PlatformEntity.IT.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[PlatformEntity.GB.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public BandyerFacility$trackUser$2$5(VideoCallParams videoCallParams, UserEntity userEntity) {
        this.$videoCallParams = videoCallParams;
        this.$user = userEntity;
    }

    @Override // com.bandyer.android_sdk.utils.provider.UserDetailsProvider
    public void onUserDetailsRequested(List<String> userAliases, Completion<Iterable<UserDetails>> completion) {
        String joinToString$default;
        Intrinsics.checkNotNullParameter(userAliases, "userAliases");
        Intrinsics.checkNotNullParameter(completion, "completion");
        List<String> list = userAliases;
        BandyerFacility.Companion.log$default(BandyerFacility.INSTANCE, "onUserDetailsRequested -> userAliases: " + CollectionsKt.joinToString$default(list, ", ", null, null, 0, null, null, 62, null), 0, 2, null);
        ArrayList arrayList = new ArrayList();
        VideoCallParams videoCallParams = this.$videoCallParams;
        UserEntity userEntity = this.$user;
        for (String str : list) {
            UserDetails.Builder builder = new UserDetails.Builder(str);
            if (Intrinsics.areEqual(str, videoCallParams.getBandyerId())) {
                int i = WhenMappings.$EnumSwitchMapping$0[userEntity.getPlatform().ordinal()];
                if (i == 1) {
                    joinToString$default = "Tu";
                } else {
                    if (i != 2) {
                        throw new NoWhenBranchMatchedException();
                    }
                    joinToString$default = "You";
                }
            } else {
                joinToString$default = CollectionsKt.joinToString$default(StringsKt.split$default((CharSequence) str, new String[]{FileUtils.HIDDEN_PREFIX}, false, 0, 6, (Object) null), StringUtils.SPACE, null, null, 0, null, new Function1() { // from class: com.moneyfarm.core.facilities.implementations.BandyerFacility$trackUser$2$5$$ExternalSyntheticLambda0
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        CharSequence onUserDetailsRequested$lambda$1$lambda$0;
                        onUserDetailsRequested$lambda$1$lambda$0 = BandyerFacility$trackUser$2$5.onUserDetailsRequested$lambda$1$lambda$0((String) obj);
                        return onUserDetailsRequested$lambda$1$lambda$0;
                    }
                }, 30, null);
            }
            arrayList.add(builder.withNickName(joinToString$default).build());
        }
        completion.success(arrayList);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final CharSequence onUserDetailsRequested$lambda$1$lambda$0(String it) {
        Intrinsics.checkNotNullParameter(it, "it");
        if (it.length() > 0) {
            StringBuilder sb = new StringBuilder();
            String valueOf = String.valueOf(it.charAt(0));
            Intrinsics.checkNotNull(valueOf, "null cannot be cast to non-null type java.lang.String");
            String upperCase = valueOf.toUpperCase(Locale.ROOT);
            Intrinsics.checkNotNullExpressionValue(upperCase, "toUpperCase(...)");
            sb.append((Object) upperCase);
            String substring = it.substring(1);
            Intrinsics.checkNotNullExpressionValue(substring, "substring(...)");
            sb.append(substring);
            it = sb.toString();
        }
        return it;
    }
}
