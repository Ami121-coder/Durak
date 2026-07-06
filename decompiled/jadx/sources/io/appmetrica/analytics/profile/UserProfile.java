package io.appmetrica.analytics.profile;

import io.appmetrica.analytics.coreutils.internal.collection.CollectionUtils;
import io.appmetrica.analytics.impl.Cdo;
import java.util.LinkedList;
import java.util.List;

/* loaded from: classes4.dex */
public class UserProfile {
    private final List a;

    /* loaded from: classes4.dex */
    public static class Builder {
        private final LinkedList a;

        private Builder() {
            this.a = new LinkedList();
        }

        /* synthetic */ Builder(int i4) {
            this();
        }

        public Builder apply(UserProfileUpdate<? extends Cdo> userProfileUpdate) {
            this.a.add(userProfileUpdate);
            return this;
        }

        public UserProfile build() {
            return new UserProfile(this.a, 0);
        }
    }

    private UserProfile(LinkedList linkedList) {
        this.a = CollectionUtils.unmodifiableListCopy(linkedList);
    }

    /* synthetic */ UserProfile(LinkedList linkedList, int i4) {
        this(linkedList);
    }

    public static Builder newBuilder() {
        return new Builder(0);
    }

    public List<UserProfileUpdate<? extends Cdo>> getUserProfileUpdates() {
        return this.a;
    }
}
